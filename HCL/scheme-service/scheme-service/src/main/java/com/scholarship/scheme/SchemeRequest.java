
package com.scholarship.scheme;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.AssertTrue;

public record SchemeRequest(

        @NotBlank(message = "Scheme name is required")
        @Size(max = 200, message = "Scheme name cannot exceed 200 characters")
        String schemeName,

        @Size(max = 1000, message = "Description cannot exceed 1000 characters")
        String description,

        @NotNull(message = "Scholarship amount is required")
        @DecimalMin(value = "0.01", message = "Amount must be greater than zero")
        BigDecimal scholarshipAmount,

        @NotNull(message = "Start date is required")
        LocalDate startDate,

        @NotNull(message = "Deadline is required")
        LocalDate deadline,

        @NotBlank(message = "Academic year is required")
        String academicYear,

        @NotBlank(message = "Status is required")
        String status
)  {
    @AssertTrue(message = "Deadline must be on or after start date")
    public boolean isDeadlineValid() {
        return startDate == null
                || deadline == null
                || !deadline.isBefore(startDate);
    }
}
