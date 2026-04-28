package com.demo.test28.controller;

import com.demo.test28.model.entity.Student;
import com.demo.test28.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService service;

    @GetMapping
    public String list(Model model, @RequestParam(defaultValue = "") String search) {
        model.addAttribute("students", service.getAll(search));
        model.addAttribute("search", search);
        return "student-list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("student", new Student());
        return "student-form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("student", service.getById(id));
        return "student-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Student student, BindingResult result) {
        if (result.hasErrors()) return "student-form";
        service.save(student);
        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/students";
    }
}