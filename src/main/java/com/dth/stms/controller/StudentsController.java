package com.dth.stms.controller;

import com.dth.stms.dto.StudentsDTO;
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
@RequestMapping("/students")
public class StudentsController {
    private static final Logger log = LoggerFactory.getLogger(StudentsController.class);

    private final StudentsService studentsService;

    public  StudentsController(StudentsService studentsService){
        this.studentsService = studentsService;
    }

    @GetMapping("/new")
    public String showCreateStudent(Model model){
        log.info("Get /new - showing create student page");
        model.addAttribute("studentDto", new StudentsDTO());
        return "add-student";
    }

    @GetMapping("/list")
    public String listStudent(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "3") int size, Model model, @RequestParam(value = "message",required = false) String message){
        log.info("Get /list - Showing student list page.");

        Page<StudentsDTO> students = studentsService.getStudents(page, size);
        model.addAttribute("students", students);
        model.addAttribute("message", message);
        return "students";
    }

    @PostMapping("/save")
    public String createStudent(@Valid @ModelAttribute("studentDto") StudentsDTO studentsDTO, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes){

        log.info("Post /save - create student request recieved");
        if(bindingResult.hasErrors()){
            return "add-student";
        }

        if(studentsService.existsByEmailIgnoreCase(studentsDTO.getEmail())){
            log.error("Post /save - email must be unique");

            bindingResult.rejectValue("email", null, "email must be unique");
            return "add-student";
        }

        studentsService.createStudent(studentsDTO);
        redirectAttributes.addAttribute("message", "student added successfully");
        return "redirect:/students/list";
    }

    @GetMapping("/{id}")
    public String getStudentById(@PathVariable Long id, Model model){
        StudentsDTO student =  studentsService.getStudentsById(id);
        model.addAttribute("student", student);

        return "view-student";
    }


    @PostMapping("/{id}/update")
    public String updateStudent(@PathVariable Long id, @Valid @ModelAttribute("studentDto") StudentsDTO studentsDTO, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes){
        log.info("Post /update - create student request recieved");
        if(bindingResult.hasErrors()){
            return "edit-student";
        }

        if(studentsService.existsByEmailIgnoreCaseAndIdNot(studentsDTO.getEmail(), id)){
            log.error("Post /update - email must be unique");

            bindingResult.rejectValue("email", null, "email must be unique");
            return "edit-student";
        }

        studentsService.updateStudent(id, studentsDTO);
        redirectAttributes.addAttribute("message", "student is updated successfully");
        return "redirect:/students/list";
    }

    @GetMapping("/{id}/edit")
    public String editStudent(@PathVariable Long id, Model model){
        StudentsDTO student =  studentsService.getStudentsById(id);
        model.addAttribute("studentDto", student);

        return "edit-student";
    }
}
