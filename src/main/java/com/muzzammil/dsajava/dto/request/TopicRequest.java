package com.muzzammil.dsajava.dto.request;

import com.muzzammil.dsajava.domain.enums.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TopicRequest(
        @NotBlank(message = "Topic name is required")
        String name,

        String description,

        @NotNull(message = "Category is required")
        Category category
) {}
