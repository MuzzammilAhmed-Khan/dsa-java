package com.muzzammil.dsajava.repository;

import com.muzzammil.dsajava.domain.Topic;
import com.muzzammil.dsajava.domain.enums.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TopicRepository extends JpaRepository<Topic, Long> {
    List<Topic> findByCategory(Category category);
    Optional<Topic> findByNameIgnoreCase(String name);
    boolean existsByNameIgnoreCase(String name);
}
