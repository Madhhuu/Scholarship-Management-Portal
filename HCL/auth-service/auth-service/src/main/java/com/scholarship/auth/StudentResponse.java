package com.scholarship.auth;

import java.math.BigDecimal;
import java.time.LocalDate;

public record StudentResponse(
        Long studentId,
        Long userId,
        String fullName,
        LocalDate dateOfBirth,
        String gender,
        String phone,
        String course,
        String academicYear,
        BigDecimal annualFamilyIncome
) {}