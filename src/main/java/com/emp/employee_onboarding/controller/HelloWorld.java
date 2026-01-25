package com.emp.employee_onboarding.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {

    @GetMapping("/world")
    public String sayHello() {
        return "Hello world";
    }
}
