package week1api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public String hello() {
        return "Welcome to CIS 530 - Week 1 REST API!";
    }

    @GetMapping("/api/info")
    public Map<String, Object> info() {

        Map<String, Object> data = new LinkedHashMap<>();

        data.put("course", "CIS 530");
        data.put("week", 1);
        data.put("technology", "Spring Boot 4");
        data.put("university", "Bellevue University");
        data.put("semester", "Winter 2026");

        return data;
    }
}