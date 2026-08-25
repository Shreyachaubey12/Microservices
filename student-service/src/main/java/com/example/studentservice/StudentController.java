package com.example.studentservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class StudentController {

    @GetMapping("/api/students/{studentId}")
    public Map<String, String> getStudent(@PathVariable String studentId) {
        return Map.of(
                "studentId", studentId,
                "name", "Amit",
                "course", "Java Full Stack"
        );
    }
}
