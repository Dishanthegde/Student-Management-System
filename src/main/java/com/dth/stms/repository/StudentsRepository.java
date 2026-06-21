package com.dth.stms.repository;

import com.dth.stms.model.Students;
import jakarta.persistence.Entity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentsRepository extends JpaRepository<Students, Long> {
    boolean existsByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
    Page<Students> findByActiveTrue(Pageable pageable);
    List<Students> findByActiveTrue();

    @EntityGraph(attributePaths = {"enrollments", "enrollments.course"})
    @Query(value = """
        select distinct s
        from Students s
        join s.enrollments e
    """,
    countQuery = """
        select count(distinct s)    
        from Students s
        join s.enrollments e
            """)
    Page<Students> findEnrolledStudents(Pageable pageable);

    @Query("""
        select s 
        from Students s
        join fetch s.enrollments e
        join fetch e.course c 
        where s.id = :id             
        """)
    Optional<Students> findEnrolledStudentsCourseDetails(@Param("id") Long id);
}
