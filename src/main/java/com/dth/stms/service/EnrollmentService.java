package com.dth.stms.service;

import com.dth.stms.dto.EnrollmentDTO;
import com.dth.stms.dto.EnrollmentSummaryDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface EnrollmentService {
    void enrollStudentToCourses(EnrollmentDTO enrollmentDTO);
    Page<EnrollmentSummaryDTO> getEnrolledStudents(int page, int size);
    EnrollmentSummaryDTO findEnrolledStudentCourseDetails(Long studentId);
    List<EnrollmentSummaryDTO> getRecentlyEnrolledStudents(int page, int size);
}
