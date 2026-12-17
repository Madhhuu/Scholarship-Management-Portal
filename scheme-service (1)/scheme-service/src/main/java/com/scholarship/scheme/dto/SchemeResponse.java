package com.scholarship.scheme.dto;

import java.math.BigDecimal;

public record SchemeResponse(
        Long id,
        String name,
        String description,
        BigDecimal annualAmount,
        String eligibilityCriteria,
        boolean active
) {
}