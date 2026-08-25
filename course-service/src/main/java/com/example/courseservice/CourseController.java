package com.example.courseservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class CourseController {

    @GetMapping("/api/courses/{courseId}")
    public Map<String, String> getCourse(@PathVariable String courseId) {
        return Map.of(
                "courseId", courseId,
                "courseName", "Java Full Stack",
                "duration", "6 Months"
        );
    }
}
