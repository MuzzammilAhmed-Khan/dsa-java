package com.muzzammil.dsajava.dto.response;

import java.util.Map;

public record StatsResponse(
        long totalProblems,
        long solved,
        long attempted,
        long notStarted,
        double solvedPercent,
        long toRevisit,
        Map<String, Long> solvedByTopic,
        Map<String, Long> totalByDifficulty,
        Map<String, Long> solvedByDifficulty
) {}
