/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.baitap2_1;

/**
 *
 * @author ADMIN
 */

import com.mycompany.baitap2_1.b1.AppConfig;
import com.mycompany.baitap2_1.b1.HelloWorld;
import com.mycompany.baitap2_1.b2.GreetingPrinter;
import com.mycompany.baitap2_1.b3.MyService;
import com.mycompany.baitap2_1.b4.Student;
import com.mycompany.baitap2_1.b4.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class Baitap2_1 implements CommandLineRunner {

    @Autowired
    private HelloWorld hello;

    @Autowired
    private GreetingPrinter printer;

    @Autowired
    private MyService service;

    @Autowired
    private StudentRepository repository;

    public static void main(String[] args) {
        SpringApplication.run(Baitap2_1.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        hello.sayHello();
        printer.printGreeting();
        service.doSomething();
        service.anotherMethod();

//        repository.addStudent(new Student(5, "abc", 20));
        repository.updateStudent(new Student(1, "bac Updated", 21));
        repository.deleteStudent(2);
        repository.getAllStudents().forEach(System.out::println);
    }
}
