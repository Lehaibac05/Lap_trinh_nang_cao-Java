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
import com.mycompany.baitap2_1.b4.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public List<Student> listAll() {
        return repository.getAllStudents();
    }

    public void add(Student student) {
         repository.addStudent(student);
    }

    public void delete(int id) {
        repository.deleteStudent(id);
    }
}