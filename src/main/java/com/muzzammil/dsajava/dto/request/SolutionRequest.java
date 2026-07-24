package com.muzzammil.dsajava.dto.request;

import jakarta.validation.constraints.NotNull;

public record SolutionRequest(
        @NotNull(message = "Problem ID is required")
        Long problemId,

        String approach,
        String code,
        String timeComplexity,
        String spaceComplexity,
        String notes
) {}
