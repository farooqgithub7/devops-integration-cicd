package com.devops.integration.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String displayMessage() {
        return "Hello, Welcome to My Spring Boot App!";
    }


}
