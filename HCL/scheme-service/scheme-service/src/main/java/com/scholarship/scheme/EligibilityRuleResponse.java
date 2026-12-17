package com.scholarship.scheme;

import java.math.BigDecimal;

public record EligibilityRuleResponse(
        Long ruleId,
        Long schemeId,
        BigDecimal minimumMarks,
        BigDecimal maximumFamilyIncome,
        String eligibleCourse,
        String eligibleCategory,
        Integer minimumAge,
        Integer maximumAge
) {}