package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class HelloWorld {

    private String message;

    public void sayHello() {
        System.out.println(message);
    }
}
