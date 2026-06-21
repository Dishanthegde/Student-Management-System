package com.dth.stms.service.impl;

import com.dth.stms.dto.StudentsDTO;
import com.dth.stms.model.Students;
import com.dth.stms.repository.StudentsRepository;
import com.dth.stms.service.StudentsService;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
@Transactional
public class StudentsServiceImpl implements StudentsService {

    private static final Logger log = LoggerFactory.getLogger(StudentsServiceImpl.class);

    private final StudentsRepository studentsRepository;
    private final ModelMapper mapper;

    public StudentsServiceImpl(StudentsRepository studentsRepository, ModelMapper mapper){
        this.studentsRepository = studentsRepository;
        this.mapper = mapper;
    }

    public boolean existsByEmailIgnoreCase(String email){
        log.info("email from create student");
        return studentsRepository.existsByEmailIgnoreCase(email);
    }

    @Override
    public boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id) {
        log.info("email from update student");
        return studentsRepository.existsByEmailIgnoreCaseAndIdNot(email, id);
    }

    @Override
    public StudentsDTO createStudent(StudentsDTO studentsDTO) {
        log.info("saving student data");

        Students students = mapper.map(studentsDTO, Students.class);

        Students saved = studentsRepository.save(students);
        return mapper.map(saved, StudentsDTO.class);
    }

    @Override
    public Page<StudentsDTO> getStudents(int page, int size) {
        log.info("list of student from: {}", page);

        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC,"id"));
        return studentsRepository.findByActiveTrue(pageRequest)
                .map(students -> mapper.map(students, StudentsDTO.class));
    }

    @Override
    @Transactional(readOnly = true)
    public StudentsDTO getStudentsById(Long id) {
        Students student = studentsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("no student found"));
        return mapper.map(student, StudentsDTO.class);
    }

    @Override
    public StudentsDTO updateStudent(Long id, StudentsDTO studentsDTO) {
        Students student = studentsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("no course found"));


        mapper.map(studentsDTO, student);

        Students updated = studentsRepository.save(student);

        return mapper.map(updated, StudentsDTO.class);
    }

    @Override
    public List<StudentsDTO> getAllStudents() {

        return studentsRepository.findByActiveTrue().stream()
                .map(students -> mapper.map(students, StudentsDTO.class))
                .collect(Collectors.toList());
    }

}
