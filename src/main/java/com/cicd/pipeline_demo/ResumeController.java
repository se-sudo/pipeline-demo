package com.cicd.pipeline_demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ResumeController {

    @GetMapping("/skills")
    public Map<String, Object> getSkills() {
        Map<String, Object> skills = new HashMap<>();


        skills.put("languages", new String[]{"Java", "Python"});
        skills.put("frameworks", new String[]{"Spring Boot"});
        skills.put("infrastructure", new String[]{"Git", "GitHub Actions", "Docker (In Progress)"});

        return skills;
    }

    @GetMapping("/education")
    public Map<String, String> getEducation() {
        Map<String, String> education = new HashMap<>();

        education.put("degree", "B.S. Computer Science");
        education.put("status", "Student");
        education.put("graduation_year", "2028");

        return education;
    }
}