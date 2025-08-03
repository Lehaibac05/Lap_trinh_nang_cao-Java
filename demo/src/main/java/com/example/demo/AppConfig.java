package com.example.demo;

import org.springframework.context.annotation.Bean;

public class AppConfig {
    @Bean
    public HelloWorld helloWorld() {
        return new HelloWorld();
    }
}
