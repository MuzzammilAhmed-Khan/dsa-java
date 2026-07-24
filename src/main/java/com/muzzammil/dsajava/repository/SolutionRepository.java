package com.muzzammil.dsajava.repository;

import com.muzzammil.dsajava.domain.Solution;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SolutionRepository extends JpaRepository<Solution, Long> {
    Optional<Solution> findByProblemId(Long problemId);
    boolean existsByProblemId(Long problemId);
}
