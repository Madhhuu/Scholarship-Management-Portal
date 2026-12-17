package com.scholarship.scheme.controller;

import com.scholarship.scheme.config.SchemeProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SchemeController {

    private final SchemeProperties properties;

    public SchemeController(SchemeProperties properties) {
        this.properties = properties;
    }

    @GetMapping("/api/v1/schemes")
    public String getSchemes() {
        return "Scholarship Scheme Service is running!";
    }

    @GetMapping("/api/v1/schemes/config")
    public SchemeProperties getConfig() {
        return properties;
    }
}