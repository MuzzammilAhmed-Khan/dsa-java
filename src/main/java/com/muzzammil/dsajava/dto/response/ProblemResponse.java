package com.muzzammil.dsajava.dto.response;

import com.muzzammil.dsajava.domain.Problem;
import com.muzzammil.dsajava.domain.enums.Difficulty;
import com.muzzammil.dsajava.domain.enums.ProgressStatus;

import java.time.LocalDateTime;

public record ProblemResponse(
        Long id,
        String title,
        String description,
        Difficulty difficulty,
        Long topicId,
        String topicName,
        String leetcodeUrl,
        String examples,
        String constraints,
        String hints,
        ProgressStatus progressStatus,
        boolean revisit,
        boolean hasSolution,
        LocalDateTime createdAt
) {
    public static ProblemResponse from(Problem problem) {
        ProgressStatus status = problem.getProgress() != null
                ? problem.getProgress().getStatus()
                : ProgressStatus.NOT_STARTED;
        boolean revisit = problem.getProgress() != null && problem.getProgress().isRevisit();
        return new ProblemResponse(
                problem.getId(),
                problem.getTitle(),
                problem.getDescription(),
                problem.getDifficulty(),
                problem.getTopic().getId(),
                problem.getTopic().getName(),
                problem.getLeetcodeUrl(),
                problem.getExamples(),
                problem.getConstraints(),
                problem.getHints(),
                status,
                revisit,
                problem.getSolution() != null,
                problem.getCreatedAt()
        );
    }
}
