package com.scholarship.scheme.entity;

import java.math.BigDecimal;

public record Scheme(
        Long id,
        String name,
        String description,
        BigDecimal annualAmount,
        String eligibilityCriteria,
        boolean active
) {
}