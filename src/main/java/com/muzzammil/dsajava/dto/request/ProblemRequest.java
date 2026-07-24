package com.muzzammil.dsajava.dto.request;

import com.muzzammil.dsajava.domain.enums.Difficulty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProblemRequest(
        @NotBlank(message = "Title is required")
        String title,

        String description,

        @NotNull(message = "Difficulty is required")
        Difficulty difficulty,

        @NotNull(message = "Topic ID is required")
        Long topicId,

        String leetcodeUrl,
        String examples,
        String constraints,
        String hints
) {}
