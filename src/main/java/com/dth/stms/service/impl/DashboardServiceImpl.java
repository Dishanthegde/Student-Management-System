package com.dth.stms.service.impl;

import com.dth.stms.dto.DashboardStatsDTO;
import com.dth.stms.repository.CourseRepository;
import com.dth.stms.repository.EnrollmentRepository;
import com.dth.stms.repository.StudentsRepository;
import com.dth.stms.service.DashboardService;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DashboardServiceImpl implements DashboardService {

    private EnrollmentRepository enrollmentRepository;
    private final StudentsRepository studentsRepository;
    private final CourseRepository courseRepository;

    public DashboardServiceImpl(final EnrollmentRepository enrollmentRepository, StudentsRepository studentsRepository, CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentsRepository = studentsRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public DashboardStatsDTO getDashboardStats() {
        long totalStudents = studentsRepository.count();
        long totalCourse = courseRepository.count();
        String topPerformingCourse = getTopPerformingCourse();

        YearMonth currentMonth = YearMonth.now();
        LocalDateTime startDate = currentMonth.atDay(1).atStartOfDay();
        LocalDateTime endDate = currentMonth.atEndOfMonth().atTime(LocalTime.MAX);

        long studentEnrolledThisMonth = enrollmentRepository.countDistinctStudentsByEnrollDateBetween(startDate, endDate);
        DashboardStatsDTO dashboardStatsDTO = new DashboardStatsDTO();
        dashboardStatsDTO.setTotalStudents(totalStudents);
        dashboardStatsDTO.setTotalCourses(totalCourse);
        dashboardStatsDTO.setTopPerformingCourse(topPerformingCourse);
        dashboardStatsDTO.setStudentsEnrolledThisMonth(studentEnrolledThisMonth);


        return dashboardStatsDTO;
    }

    private String getTopPerformingCourse(){
        return enrollmentRepository.findAll()
                .stream()
                .collect(Collectors.groupingBy(e-> e.getCourse().getCourseName(), Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("N/A");
    }
}
