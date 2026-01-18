package com.example.spring_security_Application.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/user")
    public String helloSpring(){
        return "welcome to the login page!";
    }
}
