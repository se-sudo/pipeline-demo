package com.cicd.pipelinedemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String index() {
        return "Day 1 Complete: The CI/CD Pipeline is starting!";
    }
}