package com.muzzammil.dsajava.dto.request;

import com.muzzammil.dsajava.domain.enums.ProgressStatus;
import jakarta.validation.constraints.NotNull;

public record ProgressUpdateRequest(
        @NotNull(message = "Status is required")
        ProgressStatus status,

        boolean revisit,
        String personalNotes
) {}
