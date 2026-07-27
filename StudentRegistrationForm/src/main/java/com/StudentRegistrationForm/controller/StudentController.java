package com.StudentRegistrationForm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.StudentRegistrationForm.entity.Student;
import com.StudentRegistrationForm.service.StudentService;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("student", new Student());
        return "student-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Student student) {

        // Debug
        System.out.println("================================");
        System.out.println("Student ID : " + student.getId());
        System.out.println("Student Name : " + student.getName());
        System.out.println("================================");

        service.saveStudent(student);

        return "redirect:/students";
    }

    @GetMapping("/students")
    public String students(Model model) {
        model.addAttribute("students", service.getAllStudents());
        return "student-list";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {

        Student student = service.getStudentById(id);

        model.addAttribute("student", student);

        return "student-form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {

        service.deleteStudent(id);

        return "redirect:/students";
    }
}