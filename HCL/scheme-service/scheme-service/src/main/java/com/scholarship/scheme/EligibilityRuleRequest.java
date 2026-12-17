package com.scholarship.scheme;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record EligibilityRuleRequest(

        @DecimalMin("0.0")
        @DecimalMax("100.0")
        BigDecimal minimumMarks,

        @DecimalMin("0.0")
        BigDecimal maximumFamilyIncome,

        String eligibleCourse,

        String eligibleCategory,

        @Min(1)
        @Max(100)
        Integer minimumAge,

        @Min(1)
        @Max(100)
        Integer maximumAge
) {}