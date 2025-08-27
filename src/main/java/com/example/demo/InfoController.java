package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class InfoController {

    @Autowired
    private InfoRepo repo;

    // Display all students
    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", repo.findAll());
        return "students"; // Thymeleaf template
    }

    // Add new student
    @PostMapping("/add")
    public String addStudent(@ModelAttribute InfoEntity student) {
        repo.save(student);
        return "redirect:/students";
    }

    // Update existing student
    @PostMapping("/update")
    public String updateStudent(@ModelAttribute InfoEntity student) {
        repo.save(student);
        return "redirect:/students";
    }

    // Delete student
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        repo.deleteById(id);
        return "redirect:/students";
    }
}
