package com.dth.stms.controller;


import com.dth.stms.dto.EnrollmentDTO;
import com.dth.stms.dto.EnrollmentSummaryDTO;
import com.dth.stms.service.CourseService;
import com.dth.stms.service.EnrollmentService;
import com.dth.stms.service.StudentsService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
@RequestMapping("/enrollments")
public class EnrollmentController {

    private static final Logger log = LoggerFactory.getLogger(EnrollmentController.class);

    private final CourseService courseService;
    private final StudentsService studentsService;
    private final EnrollmentService enrollmentService;

    public EnrollmentController(CourseService courseService, StudentsService studentsService, EnrollmentService enrollmentService) {
        this.courseService = courseService;
        this.studentsService = studentsService;
        this.enrollmentService = enrollmentService;
    }

    @GetMapping("/showEnroll")
    public String showEnroll(Model model) {
        log.info("Get /enrollments/showEnroll - Showing Enrollment page.");

        model.addAttribute("enrollmentDto", new EnrollmentDTO());
        model.addAttribute("courseList", courseService.getAllCourses());
        model.addAttribute("studentList", studentsService.getAllStudents());
        return "enroll-course";
    }

    @GetMapping("/enrollmentlist")
    public String enrollmentList(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "3") int size, Model model, @RequestParam(value = "message",required = false) String message){
        log.info("Get /enrollmentlist - Showing enrolled student list page.");

        Page<EnrollmentSummaryDTO> students = enrollmentService.getEnrolledStudents(page, size);
        model.addAttribute("students", students);
        model.addAttribute("message", message);
        return "enrolled-students";
    }


    @PostMapping("/enrollCourse")
    public String enrollCourse(@Valid @ModelAttribute("enrollmentDto") EnrollmentDTO enrollmentDTO, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        log.info("Post /enrollments/enrollCourse - enrollment request recieved.");

        if (bindingResult.hasErrors()) {
            model.addAttribute("courseList", courseService.getAllCourses());
            model.addAttribute("studentList", studentsService.getAllStudents());
            return "enroll-course";
        }

        enrollmentService.enrollStudentToCourses((enrollmentDTO));

        redirectAttributes.addAttribute("message", "enrollment successfull.");
        log.info("Post /enrollments/enrollcourse - enrollment successfull.");
        return "redirect:/enrollments/enrollmentlist";
    }

    @GetMapping("/getStudentEnrollmentDetails/{id}")
    public String getStudentEnrollmentDetails(@PathVariable Long id, Model model, @RequestParam(defaultValue = "enrollments") String source){

        EnrollmentSummaryDTO enrollmentSummaryDTO = enrollmentService.findEnrolledStudentCourseDetails(id);
        model.addAttribute("enrollmentSummaryDTO", enrollmentSummaryDTO);
        model.addAttribute("source", source);

        return "enrollment-details";
    }
}
