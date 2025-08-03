/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mvc_example.Controller;

import com.mycompany.mvc_example.Model.Student;
import com.mycompany.mvc_example.View.StudentView;
/**
 *
 * @author ADMIN
 */
public class StudentController {
    private Student model;
    private StudentView view;

    public StudentController (Student model, StudentView view) {
        this.model = model;
        this.view = view;
    }

    public void updateName(String name) {
        model.setName(name);
    }

    public void updateEmail(String email) {
        model.setEmail(email);
    }

    public void saveToDB() {
        model.saveToDatabase();
    }

    public void display() {
        view.showInfo(model.getName(), model.getEmail());
    }
}
