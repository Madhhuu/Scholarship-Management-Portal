
package com.scholarship.scheme;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(
    value = "/api/v1/schemes",
    produces = {
        MediaType.APPLICATION_JSON_VALUE,
        MediaType.APPLICATION_XML_VALUE
    }
)
public class SchemeController {

    private final SchemeService schemeService;
    private final EligibilityRuleService eligibilityRuleService;

    public SchemeController(
            SchemeService schemeService,
            EligibilityRuleService eligibilityRuleService) {

        this.schemeService = schemeService;
        this.eligibilityRuleService = eligibilityRuleService;
    }

    // Create a new scholarship scheme
    @PostMapping
    public ResponseEntity<SchemeResponse> createScheme(
            @Valid @RequestBody SchemeRequest request) {

        SchemeResponse response =
                schemeService.createScheme(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get all schemes with pagination
    @GetMapping
    public ResponseEntity<Page<SchemeResponse>> getAllSchemes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        if (page < 0 || size < 1 || size > 100) {
            return ResponseEntity.badRequest().build();
        }

        Pageable pageable = PageRequest.of(page, size);

        return ResponseEntity.ok(
                schemeService.getAllSchemes(pageable)
        );
    }

    // Get one scheme by ID
    @GetMapping("/{schemeId}")
    public ResponseEntity<SchemeResponse> getSchemeById(
            @PathVariable Long schemeId) {

        if (schemeId <= 0) {
            return ResponseEntity.badRequest().build();
        }

        return schemeService.getSchemeById(schemeId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Add eligibility rule to a scheme
    @PostMapping("/{schemeId}/eligibility")
    public ResponseEntity<EligibilityRuleResponse> createEligibilityRule(
            @PathVariable Long schemeId,
            @Valid @RequestBody EligibilityRuleRequest request) {

        if (schemeId <= 0) {
            return ResponseEntity.badRequest().build();
        }

        EligibilityRuleResponse response =
                eligibilityRuleService.createRule(schemeId, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get eligibility rules for a scheme
    @GetMapping("/{schemeId}/eligibility")
    public ResponseEntity<List<EligibilityRule>> getEligibilityRules(
            @PathVariable Long schemeId) {

        if (schemeId <= 0) {
            return ResponseEntity.badRequest().build();
        }

        if (!schemeService.schemeExists(schemeId)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                schemeService.getEligibilityRules(schemeId)
        );
    }
}
