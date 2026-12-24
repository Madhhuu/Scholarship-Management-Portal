package com.scholarship.day42;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateApplicationRequest(
        @NotNull @Positive Long studentId,
        @NotNull @Positive Long schemeId
) {}
