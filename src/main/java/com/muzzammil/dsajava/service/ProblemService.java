package com.muzzammil.dsajava.service;

import com.muzzammil.dsajava.domain.Problem;
import com.muzzammil.dsajava.domain.Progress;
import com.muzzammil.dsajava.domain.Topic;
import com.muzzammil.dsajava.domain.enums.Difficulty;
import com.muzzammil.dsajava.domain.enums.ProgressStatus;
import com.muzzammil.dsajava.dto.request.ProblemRequest;
import com.muzzammil.dsajava.dto.response.ProblemResponse;
import com.muzzammil.dsajava.exception.ResourceNotFoundException;
import com.muzzammil.dsajava.repository.ProblemRepository;
import com.muzzammil.dsajava.repository.ProgressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProblemService {

    private final ProblemRepository problemRepository;
    private final ProgressRepository progressRepository;
    private final TopicService topicService;

    public List<ProblemResponse> getAll() {
        return problemRepository.findAll().stream()
                .map(ProblemResponse::from)
                .toList();
    }

    public List<ProblemResponse> getByTopic(Long topicId) {
        return problemRepository.findByTopicId(topicId).stream()
                .map(ProblemResponse::from)
                .toList();
    }

    public List<ProblemResponse> getByDifficulty(Difficulty difficulty) {
        return problemRepository.findByDifficulty(difficulty).stream()
                .map(ProblemResponse::from)
                .toList();
    }

    public List<ProblemResponse> getByTopicAndDifficulty(Long topicId, Difficulty difficulty) {
        return problemRepository.findByTopicIdAndDifficulty(topicId, difficulty).stream()
                .map(ProblemResponse::from)
                .toList();
    }

    public List<ProblemResponse> getByStatus(ProgressStatus status) {
        return problemRepository.findByProgressStatus(status).stream()
                .map(ProblemResponse::from)
                .toList();
    }

    public List<ProblemResponse> getToRevisit() {
        return problemRepository.findByRevisitTrue().stream()
                .map(ProblemResponse::from)
                .toList();
    }

    public ProblemResponse getById(Long id) {
        return ProblemResponse.from(findById(id));
    }

    @Transactional
    public ProblemResponse create(ProblemRequest request) {
        Topic topic = topicService.findById(request.topicId());
        Problem problem = Problem.builder()
                .title(request.title())
                .description(request.description())
                .difficulty(request.difficulty())
                .topic(topic)
                .leetcodeUrl(request.leetcodeUrl())
                .examples(request.examples())
                .constraints(request.constraints())
                .hints(request.hints())
                .build();
        Problem saved = problemRepository.save(problem);

        Progress progress = Progress.builder()
                .problem(saved)
                .build();
        progressRepository.save(progress);

        return ProblemResponse.from(problemRepository.findById(saved.getId()).orElseThrow());
    }

    @Transactional
    public ProblemResponse update(Long id, ProblemRequest request) {
        Problem problem = findById(id);
        Topic topic = topicService.findById(request.topicId());
        problem.setTitle(request.title());
        problem.setDescription(request.description());
        problem.setDifficulty(request.difficulty());
        problem.setTopic(topic);
        problem.setLeetcodeUrl(request.leetcodeUrl());
        problem.setExamples(request.examples());
        problem.setConstraints(request.constraints());
        problem.setHints(request.hints());
        return ProblemResponse.from(problemRepository.save(problem));
    }

    @Transactional
    public void delete(Long id) {
        findById(id);
        problemRepository.deleteById(id);
    }

    public Problem findById(Long id) {
        return problemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Problem", id));
    }
}
