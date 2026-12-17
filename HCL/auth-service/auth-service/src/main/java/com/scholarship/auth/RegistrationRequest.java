
package com.scholarship.auth;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record RegistrationRequest(

    // Login details
    @NotBlank(message = "Username is required")
    String username,

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    String email,

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must contain at least 8 characters")
    String password,

    // Student details
    @NotBlank(message = "Full name is required")
    String fullName,

    @NotNull(message = "Date of birth is required")
    LocalDate dateOfBirth,

    String gender,

    String phone,

    @NotNull(message = "Institute ID is required")
    Long instituteId,

    String course,

    String academicYear,

    BigDecimal annualFamilyIncome

) {}
