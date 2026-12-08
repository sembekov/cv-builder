package com.example.cvbuilder.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ImproveSummaryRequest(
    @NotBlank @Size(max = 2000) String summary
) {

}

