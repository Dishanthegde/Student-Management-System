package com.dth.stms.service.impl;

import com.dth.stms.dto.CourseDTO;
import com.dth.stms.dto.EnrollmentDTO;
import com.dth.stms.dto.EnrollmentSummaryDTO;
import com.dth.stms.dto.StudentsDTO;
import com.dth.stms.model.Courses;
import com.dth.stms.model.Enrollment;
import com.dth.stms.model.Students;
import com.dth.stms.repository.CourseRepository;
import com.dth.stms.repository.EnrollmentRepository;
import com.dth.stms.repository.StudentsRepository;
import com.dth.stms.service.EnrollmentService;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private static final Logger log = LoggerFactory.getLogger(EnrollmentServiceImpl.class);

    private EnrollmentRepository enrollmentRepository;
    private final StudentsRepository studentsRepository;
    private final CourseRepository courseRepository;
    private final ModelMapper mapper;

    public EnrollmentServiceImpl(final EnrollmentRepository enrollmentRepository, StudentsRepository studentsRepository, CourseRepository courseRepository, ModelMapper mapper) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentsRepository = studentsRepository;
        this.courseRepository = courseRepository;
        this.mapper = mapper;
    }

    @Override
    public void enrollStudentToCourses(EnrollmentDTO enrollmentDTO) {
        log.info("request from enrollStudentToCourses");

        Students student = studentsRepository.findById(enrollmentDTO.getStudentId())
                .orElseThrow(()-> new RuntimeException("student not found"));

        for(Long courseId : enrollmentDTO.getCourseIds()){
            Courses course = courseRepository.findById(courseId)
                    .orElseThrow(()->new RuntimeException("course not found"));

            if(enrollmentRepository.existsByStudentIdAndCourseId(enrollmentDTO.getStudentId(), courseId)){
                continue;
            }

            Enrollment enrollment = new Enrollment();
            enrollment.setStudent(student);
            enrollment.setCourse(course);

            student.getEnrollments().add(enrollment);
            course.getEnrollments().add(enrollment);

            enrollmentRepository.save(enrollment);
        }
    }

    @Override
    public Page<EnrollmentSummaryDTO> getEnrolledStudents(int page, int size) {
        log.info("list of enrolled students from : {}", page);

        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC,"id"));
        return studentsRepository.findEnrolledStudents(pageRequest)
                .map(students -> {
                    EnrollmentSummaryDTO dto = new EnrollmentSummaryDTO();
                    dto.setStudentId(students.getId());
                    dto.setStudentName(students.getFirstName() + " " + students.getLastName());
                    dto.setEmail(students.getEmail());

                    dto.setCourseCount(students.getEnrollments().size());
                    BigDecimal totalFee = students.getEnrollments().stream()
                            .map(enrollment -> enrollment.getCourse().getFee())
                            .filter(fee -> fee != null)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    dto.setTotalFee(totalFee);
                    return dto;
                });
    }

    @Override
    public EnrollmentSummaryDTO findEnrolledStudentCourseDetails(Long studentId) {
        Students students = studentsRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("student not found"));

        return studentsRepository.findEnrolledStudentsCourseDetails(studentId)
                .map(students1 -> {
                    EnrollmentSummaryDTO dto = new EnrollmentSummaryDTO();
                    dto.setStudentId(students.getId());
                    dto.setStudentName(students.getFirstName() + " " + students.getLastName());
                    dto.setEmail(students.getEmail());

                    dto.setCourseCount(students.getEnrollments().size());
                    BigDecimal totalFee = students.getEnrollments().stream()
                            .map(enrollment -> enrollment.getCourse().getFee())
                            .filter(fee -> fee != null)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    dto.setTotalFee(totalFee);

                    List<CourseDTO> courseList = students.getEnrollments().stream()
                            .map(enrollment-> enrollment.getCourse())
                            .map(courses -> mapper.map(courses, CourseDTO.class))
                            .collect(Collectors.toList());

                    dto.setCourseList(courseList);
                    return dto;
                })
                .orElseThrow(() -> new RuntimeException("student not found"));

    }

    @Override
    public List<EnrollmentSummaryDTO> getRecentlyEnrolledStudents(int page, int size) {
        log.info("list of recently enrolled students from : {}", page);


        PageRequest pageRequest = PageRequest.of(0, 4, Sort.by(Sort.Direction.DESC,"id"));
        return studentsRepository.findEnrolledStudents(pageRequest)
                .map(students -> {
                    EnrollmentSummaryDTO dto = new EnrollmentSummaryDTO();
                    dto.setStudentId(students.getId());
                    dto.setStudentName(students.getFirstName() + " " + students.getLastName());
                    dto.setEmail(students.getEmail());

                    dto.setCourseCount(students.getEnrollments().size());
                    BigDecimal totalFee = students.getEnrollments().stream()
                            .map(enrollment -> enrollment.getCourse().getFee())
                            .filter(fee -> fee != null)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    dto.setTotalFee(totalFee);
                    return dto;
                }).getContent();

    }
}
