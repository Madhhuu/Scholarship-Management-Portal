package com.scholarship.scheme.dto;

import java.math.BigDecimal;

public record SchemeRequest(
        String name,
        String description,
        BigDecimal annualAmount,
        String eligibilityCriteria,
        boolean active
) {
}