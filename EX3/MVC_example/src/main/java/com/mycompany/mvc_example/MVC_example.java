/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mvc_example;

import com.mycompany.mvc_example.Controller.StudentController;
import com.mycompany.mvc_example.Model.Student;
import com.mycompany.mvc_example.View.StudentView;


/**
 *
 * @author ADMIN
 */
public class MVC_example {

    public static void main(String[] args) {
        Student model = new Student("Nguyen Thi Dieu", "dieu@gmail.com");
        StudentView view = new StudentView();
        StudentController controller = new StudentController(model, view);

        controller.display();
        
        controller.updateName("Le Hai Bac");
        controller.updateEmail("lehbac05@gmail.com");

        controller.display();
        controller.saveToDB();
    }
}

