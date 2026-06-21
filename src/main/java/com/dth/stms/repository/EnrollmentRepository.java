package com.dth.stms.repository;

import com.dth.stms.model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    boolean existsByStudentIdAndCourseId(Long studntId, Long courseId);
    @Query("""
            select count(distinct e.student.id) from
            Enrollment e
            where e.enrolledDate between :startDate and :endDate
            """)
    long countDistinctStudentsByEnrollDateBetween(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
}
