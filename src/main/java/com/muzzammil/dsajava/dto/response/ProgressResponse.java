package com.muzzammil.dsajava.dto.response;

import com.muzzammil.dsajava.domain.Progress;
import com.muzzammil.dsajava.domain.enums.Difficulty;
import com.muzzammil.dsajava.domain.enums.ProgressStatus;

import java.time.LocalDateTime;

public record ProgressResponse(
        Long id,
        Long problemId,
        String problemTitle,
        Difficulty difficulty,
        String topicName,
        ProgressStatus status,
        int attempts,
        boolean revisit,
        String personalNotes,
        LocalDateTime solvedAt
) {
    public static ProgressResponse from(Progress progress) {
        return new ProgressResponse(
                progress.getId(),
                progress.getProblem().getId(),
                progress.getProblem().getTitle(),
                progress.getProblem().getDifficulty(),
                progress.getProblem().getTopic().getName(),
                progress.getStatus(),
                progress.getAttempts(),
                progress.isRevisit(),
                progress.getPersonalNotes(),
                progress.getSolvedAt()
        );
    }
}
