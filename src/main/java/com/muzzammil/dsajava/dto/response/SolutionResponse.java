package com.muzzammil.dsajava.dto.response;

import com.muzzammil.dsajava.domain.Solution;

import java.time.LocalDateTime;

public record SolutionResponse(
        Long id,
        Long problemId,
        String problemTitle,
        String approach,
        String code,
        String timeComplexity,
        String spaceComplexity,
        String notes,
        LocalDateTime updatedAt
) {
    public static SolutionResponse from(Solution solution) {
        return new SolutionResponse(
                solution.getId(),
                solution.getProblem().getId(),
                solution.getProblem().getTitle(),
                solution.getApproach(),
                solution.getCode(),
                solution.getTimeComplexity(),
                solution.getSpaceComplexity(),
                solution.getNotes(),
                solution.getUpdatedAt()
        );
    }
}
