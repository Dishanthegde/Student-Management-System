package com.dth.stms.service.impl;

import com.dth.stms.model.Courses;
import org.modelmapper.ModelMapper;
import com.dth.stms.dto.CourseDTO;
import com.dth.stms.service.CourseService;
import com.dth.stms.repository.CourseRepository;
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
public class CourseServiceImpl implements CourseService {
    private static final Logger log = LoggerFactory.getLogger(CourseServiceImpl.class);

    private final CourseRepository courseRepository;
    private final ModelMapper mapper;

    CourseServiceImpl(CourseRepository courseRepository, ModelMapper mapper){
        this.courseRepository = courseRepository;
        this.mapper = mapper;
    }

    @Override
    public CourseDTO createCourse(CourseDTO courseDTO){
        log.info("creating course with code: {}", courseDTO.getCourseCode());
        Courses courses = mapper.map(courseDTO, Courses.class);
        courseRepository.save(courses);
        return mapper.map(courses, CourseDTO.class);
    }

    @Override
    public boolean existsByCourseCode(String code) {
        log.info("checking if code exists: {}", code);
        return courseRepository.existsByCourseCodeIgnoreCase(code);
    }

    @Override
    public boolean existsByCourseCodeAndIdNot(String code, Long id) {
        return courseRepository.existsByCourseCodeIgnoreCaseAndIdNot(code, id);
    }

    @Override
    public Page<CourseDTO> getCourses(int page, int size) {
        log.info("list of course from: {}", page);

        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC,"id"));
        return courseRepository.findByActiveTrue(pageRequest)
                .map(courses -> mapper.map(courses, CourseDTO.class));
    }

    @Override
    @Transactional(readOnly = true)
    public CourseDTO getCourseById(Long id) {
        Courses course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("no course found"));
        return mapper.map(course, CourseDTO.class);
    }

    @Override
    public CourseDTO updateCourse(Long id, CourseDTO courseDTO) {
        Courses course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("no course found"));


        mapper.map(courseDTO, course);

        Courses updated = courseRepository.save(course);

        return mapper.map(updated, CourseDTO.class);
    }

    @Override
    public List<CourseDTO> getAllCourses() {

        return courseRepository.findByActiveTrue(Sort.by("courseName")).stream()
                .map(courses -> mapper.map(courses, CourseDTO.class))
                .collect(Collectors.toList());
    }
}
