package com.example.cvbuilder.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record WorkExperienceRequest(
        @NotBlank(message = "Company name is required")
        String companyName,
        @NotBlank(message = "Position is required")
        String position,
        @NotBlank(message = "Description is required")
        String description,
        @NotNull(message = "Job date beginning is required")
        LocalDate startDate,

        LocalDate endDate
) {
}
