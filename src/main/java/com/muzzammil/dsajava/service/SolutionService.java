package com.muzzammil.dsajava.service;

import com.muzzammil.dsajava.domain.Problem;
import com.muzzammil.dsajava.domain.Solution;
import com.muzzammil.dsajava.dto.request.SolutionRequest;
import com.muzzammil.dsajava.dto.response.SolutionResponse;
import com.muzzammil.dsajava.exception.ResourceNotFoundException;
import com.muzzammil.dsajava.repository.SolutionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SolutionService {

    private final SolutionRepository solutionRepository;
    private final ProblemService problemService;

    public SolutionResponse getByProblemId(Long problemId) {
        return solutionRepository.findByProblemId(problemId)
                .map(SolutionResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Solution for problem", problemId));
    }

    @Transactional
    public SolutionResponse createOrUpdate(SolutionRequest request) {
        Problem problem = problemService.findById(request.problemId());

        Solution solution = solutionRepository.findByProblemId(request.problemId())
                .orElse(Solution.builder().problem(problem).build());

        solution.setApproach(request.approach());
        solution.setCode(request.code());
        solution.setTimeComplexity(request.timeComplexity());
        solution.setSpaceComplexity(request.spaceComplexity());
        solution.setNotes(request.notes());

        return SolutionResponse.from(solutionRepository.save(solution));
    }

    @Transactional
    public void delete(Long problemId) {
        Solution solution = solutionRepository.findByProblemId(problemId)
                .orElseThrow(() -> new ResourceNotFoundException("Solution for problem", problemId));
        solutionRepository.delete(solution);
    }
}
