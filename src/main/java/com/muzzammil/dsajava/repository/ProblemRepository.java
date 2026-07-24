package com.muzzammil.dsajava.repository;

import com.muzzammil.dsajava.domain.Problem;
import com.muzzammil.dsajava.domain.enums.Difficulty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProblemRepository extends JpaRepository<Problem, Long> {
    List<Problem> findByTopicId(Long topicId);
    List<Problem> findByDifficulty(Difficulty difficulty);
    List<Problem> findByTopicIdAndDifficulty(Long topicId, Difficulty difficulty);

    @Query("SELECT p FROM Problem p WHERE p.progress.status = :status")
    List<Problem> findByProgressStatus(com.muzzammil.dsajava.domain.enums.ProgressStatus status);

    @Query("SELECT p FROM Problem p WHERE p.progress.revisit = true")
    List<Problem> findByRevisitTrue();

    long countByTopicId(Long topicId);
    long countByDifficulty(Difficulty difficulty);
}
