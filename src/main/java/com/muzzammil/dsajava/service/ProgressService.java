package com.muzzammil.dsajava.service;

import com.muzzammil.dsajava.domain.Progress;
import com.muzzammil.dsajava.domain.enums.ProgressStatus;
import com.muzzammil.dsajava.dto.request.ProgressUpdateRequest;
import com.muzzammil.dsajava.dto.response.ProgressResponse;
import com.muzzammil.dsajava.exception.ResourceNotFoundException;
import com.muzzammil.dsajava.repository.ProgressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProgressService {

    private final ProgressRepository progressRepository;

    public List<ProgressResponse> getAll() {
        return progressRepository.findAll().stream()
                .map(ProgressResponse::from)
                .toList();
    }

    public ProgressResponse getByProblemId(Long problemId) {
        return progressRepository.findByProblemId(problemId)
                .map(ProgressResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Progress for problem", problemId));
    }

    public List<ProgressResponse> getByStatus(ProgressStatus status) {
        return progressRepository.findByStatus(status).stream()
                .map(ProgressResponse::from)
                .toList();
    }

    public List<ProgressResponse> getToRevisit() {
        return progressRepository.findByRevisitTrue().stream()
                .map(ProgressResponse::from)
                .toList();
    }

    @Transactional
    public ProgressResponse update(Long problemId, ProgressUpdateRequest request) {
        Progress progress = progressRepository.findByProblemId(problemId)
                .orElseThrow(() -> new ResourceNotFoundException("Progress for problem", problemId));

        ProgressStatus previous = progress.getStatus();
        progress.setStatus(request.status());
        progress.setRevisit(request.revisit());
        progress.setPersonalNotes(request.personalNotes());

        if (request.status() == ProgressStatus.ATTEMPTED || request.status() == ProgressStatus.SOLVED) {
            progress.setAttempts(progress.getAttempts() + 1);
        }

        if (request.status() == ProgressStatus.SOLVED && previous != ProgressStatus.SOLVED) {
            progress.setSolvedAt(LocalDateTime.now());
        } else if (request.status() != ProgressStatus.SOLVED) {
            progress.setSolvedAt(null);
        }

        return ProgressResponse.from(progressRepository.save(progress));
    }
}
