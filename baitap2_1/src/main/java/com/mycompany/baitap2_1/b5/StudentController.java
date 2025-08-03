/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baitap2_1.b5;

/**
 *
 * @author ADMIN
 */
import com.mycompany.baitap2_1.b4.Student;
import com.mycompany.baitap2_1.b5.StudentService;
import com.mycompany.baitap2_1.b4.Student;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService service;

//    @GetMapping
//    public String listStudents(Model model) {
//        model.addAttribute("students", service.listAll());
//        return "students";
//    }
    
    @GetMapping
    public String listStudents(Model model) {
        List<Student> list = service.listAll();
        System.out.println("Students loaded: " + list.size()); // ✅ Debug
        model.addAttribute("students", list);
        return "students";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("student", new Student());
        return "addStudent";
    }

    @PostMapping("/add")
    public String addStudent(@ModelAttribute Student student) {
        service.add(student);
        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        service.delete(id);
        return "redirect:/students";
    }
}