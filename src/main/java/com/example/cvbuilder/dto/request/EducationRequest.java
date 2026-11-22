package com.example.cvbuilder.dto.request;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record EducationRequest(
        @NotBlank(message = "Institution must not be blank")
        String institution,
        @NotBlank(message = "Degree name is required")
        String degree,
        @NotBlank(message = "Field of study is required")
        String fieldOfStudy,
        LocalDate startDate,
        LocalDate endDate
) {
}
