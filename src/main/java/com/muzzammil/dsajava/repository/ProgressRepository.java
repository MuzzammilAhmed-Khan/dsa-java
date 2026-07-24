package com.muzzammil.dsajava.repository;

import com.muzzammil.dsajava.domain.Progress;
import com.muzzammil.dsajava.domain.enums.ProgressStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProgressRepository extends JpaRepository<Progress, Long> {
    Optional<Progress> findByProblemId(Long problemId);
    List<Progress> findByStatus(ProgressStatus status);
    List<Progress> findByRevisitTrue();
    long countByStatus(ProgressStatus status);
}
