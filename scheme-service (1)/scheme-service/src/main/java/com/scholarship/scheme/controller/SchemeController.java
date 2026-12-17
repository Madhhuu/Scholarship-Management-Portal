
package com.scholarship.scheme.controller;

import com.scholarship.scheme.config.SchemeProperties;
import com.scholarship.scheme.dto.SchemeRequest;
import com.scholarship.scheme.dto.SchemeResponse;
import com.scholarship.scheme.service.SchemeService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/schemes")
public class SchemeController {

    private final SchemeService schemeService;
    private final SchemeProperties properties;

    public SchemeController(
            SchemeService schemeService,
            SchemeProperties properties) {
        this.schemeService = schemeService;
        this.properties = properties;
    }

    // CREATE SCHEME
    @PostMapping
    public ResponseEntity<SchemeResponse> createScheme(
            @RequestBody SchemeRequest request) {

        SchemeResponse response =
                schemeService.createScheme(request);

        URI location = URI.create(
                "/api/v1/schemes/" + response.id()
        );

        return ResponseEntity.created(location).body(response);
    }

    // GET ALL SCHEMES AND SEARCH
    @GetMapping
    public ResponseEntity<List<SchemeResponse>> getAllSchemes(
            @RequestParam(required = false) String keyword) {

        return ResponseEntity.ok(
                schemeService.getAllSchemes(keyword)
        );
    }

    // GET SCHEME BY ID
    @GetMapping("/{id}")
    public ResponseEntity<SchemeResponse> getSchemeById(
            @PathVariable Long id) {

        SchemeResponse response =
                schemeService.getSchemeById(id);

        if (response == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }

    // UPDATE SCHEME
    @PutMapping("/{id}")
    public ResponseEntity<SchemeResponse> updateScheme(
            @PathVariable Long id,
            @RequestBody SchemeRequest request) {

        SchemeResponse response =
                schemeService.updateScheme(id, request);

        if (response == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }

    // DELETE SCHEME
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteScheme(
            @PathVariable Long id) {

        boolean deleted = schemeService.deleteScheme(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    // DAY 26 CONFIGURATION ENDPOINT
    @GetMapping("/config")
    public SchemeProperties getConfig() {
        return properties;
    }
}
