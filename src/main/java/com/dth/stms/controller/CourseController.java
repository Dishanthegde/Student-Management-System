package com.dth.stms.controller;


import com.dth.stms.dto.CourseDTO;
import com.dth.stms.service.CourseService;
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
@RequestMapping("/courses")
public class CourseController {
    private static final Logger log = LoggerFactory.getLogger(CourseController.class);


    private final CourseService courseService;

    CourseController(CourseService courseService){
        this.courseService = courseService;
    }

    @GetMapping("/new")
    public String showCreateCourse(Model model){
        log.info("Get /courses/new - Showing create course page.");
        model.addAttribute("courseDto", new CourseDTO());
        return "add-course";
    }

    @GetMapping("/list")
    public String listCourses(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "3") int size, Model model, @RequestParam(value = "message",required = false) String message){
        log.info("Get /courses/list - Showing course list page.");

        Page<CourseDTO> courses = courseService.getCourses(page, size);
        model.addAttribute("courses", courses);
        model.addAttribute("message", message);
        return "courses";
    }

    @PostMapping
    public String createCourse(@Valid @ModelAttribute("courseDto") CourseDTO courseDTO, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes){
        log.info("Post /courses - create course recieved.");
        if(bindingResult.hasErrors()){
            log.error("Post /courses - page return due to validation error.");
            return "add-course";
        }

        if(courseService.existsByCourseCode(courseDTO.getCourseCode())){
            log.error("Post /courses - Code must be unique.");
            bindingResult.rejectValue("courseCode", "error.courseCode","code must be unique");
            return "add-course";
        }

        courseService.createCourse(courseDTO);
        redirectAttributes.addAttribute("message", "course created succesfully.");
        log.info("Post /courses - created course successfully.");
        return "redirect:/courses/list";
    }

    @GetMapping("/{id}")
    public String getCourseById(@PathVariable Long id, Model model){
        CourseDTO course =  courseService.getCourseById(id);
        model.addAttribute("course", course);

        return "view-course";
    }

    @GetMapping("/{id}/edit")
    public String editCourse(@PathVariable Long id, Model model){
        CourseDTO course =  courseService.getCourseById(id);
        model.addAttribute("courseDto", course);

        return "edit-course";
    }

    @PostMapping("/{id}/update")
    public String updateCourse(@PathVariable Long id, @Valid @ModelAttribute("courseDto") CourseDTO courseDTO, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes){
        log.info("Post/{id}/update  -update course request recieved.");
        if(bindingResult.hasErrors()){
            log.error("Post/{id}/update - page return due to validation error.");
            return "edit-course";
        }

        if(courseService.existsByCourseCodeAndIdNot(courseDTO.getCourseCode(), id)){
            log.error("Post/{id}/update  - Code must be unique.");
            bindingResult.rejectValue("courseCode", "error.courseCode","code must be unique");
            return "edit-course";
        }



        courseService.updateCourse(id, courseDTO);
        redirectAttributes.addAttribute("message", "course updated succesfully.");
        log.info("Post/{id}/update  - course updated successfully.");
        return "redirect:/courses/list";
    }
}
