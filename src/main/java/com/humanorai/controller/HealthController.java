package com.humanorai.controller;

import org.springframework.web.bind.annotation. GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "message", "Human or AI Backend is running");
    }

    @GetMapping("/api/health")
    public Map<String, String> apiHealth() {
        return Map. of("status", "OK", "service", "humanorai-backend");
    }
}