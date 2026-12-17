package com.scholarship.scheme;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record SchemeResponse(
        Long schemeId,
        String schemeName,
        String description,
        BigDecimal scholarshipAmount,
        LocalDate startDate,
        LocalDate deadline,
        String academicYear,
        String status,
        LocalDateTime createdAt
) {}