
package com.devops.platform.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class DevopsController {

    @GetMapping("/")
    public String home() {
        return "Welcome to DevOps CI/CD Platform!";
    }

    @GetMapping("/api/info")
    public Map<String, String> info() {
        return Map.of(
            "project", "DevOps Automation Platform",
            "version", "1.0.0",
            "status", "Running"
        );
    }
}

