package com.dth.stms.service;

import com.dth.stms.dto.EnrollmentSummaryDTO;
import com.dth.stms.dto.StudentsDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface StudentsService {
    boolean existsByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
    StudentsDTO createStudent(StudentsDTO studentsDTO);
    Page<StudentsDTO> getStudents(int page, int size);
    StudentsDTO getStudentsById(Long id);
    StudentsDTO updateStudent(Long id, StudentsDTO studentsDTO);
    List<StudentsDTO> getAllStudents();
}
