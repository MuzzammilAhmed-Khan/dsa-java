package com.muzzammil.dsajava.dto.response;

import com.muzzammil.dsajava.domain.Topic;
import com.muzzammil.dsajava.domain.enums.Category;

import java.time.LocalDateTime;

public record TopicResponse(
        Long id,
        String name,
        String description,
        Category category,
        int problemCount,
        LocalDateTime createdAt
) {
    public static TopicResponse from(Topic topic) {
        return new TopicResponse(
                topic.getId(),
                topic.getName(),
                topic.getDescription(),
                topic.getCategory(),
                topic.getProblems().size(),
                topic.getCreatedAt()
        );
    }
}
