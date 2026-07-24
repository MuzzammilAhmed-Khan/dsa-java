package com.muzzammil.dsajava.service;

import com.muzzammil.dsajava.domain.enums.Difficulty;
import com.muzzammil.dsajava.domain.enums.ProgressStatus;
import com.muzzammil.dsajava.dto.response.StatsResponse;
import com.muzzammil.dsajava.repository.ProblemRepository;
import com.muzzammil.dsajava.repository.ProgressRepository;
import com.muzzammil.dsajava.repository.TopicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StatsService {

    private final ProblemRepository problemRepository;
    private final ProgressRepository progressRepository;
    private final TopicRepository topicRepository;

    public StatsResponse getStats() {
        long total = problemRepository.count();
        long solved = progressRepository.countByStatus(ProgressStatus.SOLVED);
        long attempted = progressRepository.countByStatus(ProgressStatus.ATTEMPTED);
        long notStarted = progressRepository.countByStatus(ProgressStatus.NOT_STARTED);
        long toRevisit = progressRepository.findByRevisitTrue().size();

        double solvedPercent = total == 0 ? 0 : Math.round((solved * 100.0 / total) * 10.0) / 10.0;

        Map<String, Long> solvedByTopic = new LinkedHashMap<>();
        topicRepository.findAll().forEach(topic ->
                solvedByTopic.put(topic.getName(), problemRepository.findByProgressStatus(ProgressStatus.SOLVED)
                        .stream()
                        .filter(p -> p.getTopic().getId().equals(topic.getId()))
                        .count())
        );

        Map<String, Long> totalByDifficulty = new LinkedHashMap<>();
        Map<String, Long> solvedByDifficulty = new LinkedHashMap<>();
        for (Difficulty d : Difficulty.values()) {
            totalByDifficulty.put(d.name(), problemRepository.countByDifficulty(d));
            solvedByDifficulty.put(d.name(), problemRepository.findByProgressStatus(ProgressStatus.SOLVED)
                    .stream()
                    .filter(p -> p.getDifficulty() == d)
                    .count());
        }

        return new StatsResponse(total, solved, attempted, notStarted, solvedPercent,
                toRevisit, solvedByTopic, totalByDifficulty, solvedByDifficulty);
    }
}
