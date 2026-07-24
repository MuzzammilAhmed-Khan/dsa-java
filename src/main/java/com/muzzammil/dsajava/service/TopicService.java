package com.muzzammil.dsajava.service;

import com.muzzammil.dsajava.domain.Topic;
import com.muzzammil.dsajava.domain.enums.Category;
import com.muzzammil.dsajava.dto.request.TopicRequest;
import com.muzzammil.dsajava.dto.response.TopicResponse;
import com.muzzammil.dsajava.exception.ResourceNotFoundException;
import com.muzzammil.dsajava.repository.TopicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TopicService {

    private final TopicRepository topicRepository;

    public List<TopicResponse> getAll() {
        return topicRepository.findAll().stream()
                .map(TopicResponse::from)
                .toList();
    }

    public List<TopicResponse> getByCategory(Category category) {
        return topicRepository.findByCategory(category).stream()
                .map(TopicResponse::from)
                .toList();
    }

    public TopicResponse getById(Long id) {
        return TopicResponse.from(findById(id));
    }

    @Transactional
    public TopicResponse create(TopicRequest request) {
        if (topicRepository.existsByNameIgnoreCase(request.name())) {
            throw new IllegalArgumentException("Topic already exists: " + request.name());
        }
        Topic topic = Topic.builder()
                .name(request.name())
                .description(request.description())
                .category(request.category())
                .build();
        return TopicResponse.from(topicRepository.save(topic));
    }

    @Transactional
    public TopicResponse update(Long id, TopicRequest request) {
        Topic topic = findById(id);
        topic.setName(request.name());
        topic.setDescription(request.description());
        topic.setCategory(request.category());
        return TopicResponse.from(topicRepository.save(topic));
    }

    @Transactional
    public void delete(Long id) {
        findById(id);
        topicRepository.deleteById(id);
    }

    public Topic findById(Long id) {
        return topicRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Topic", id));
    }
}
