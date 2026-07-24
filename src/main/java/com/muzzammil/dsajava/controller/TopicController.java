package com.muzzammil.dsajava.controller;

import com.muzzammil.dsajava.domain.enums.Category;
import com.muzzammil.dsajava.dto.request.TopicRequest;
import com.muzzammil.dsajava.dto.response.ApiResponse;
import com.muzzammil.dsajava.dto.response.TopicResponse;
import com.muzzammil.dsajava.service.TopicService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/topics")
@RequiredArgsConstructor
@Tag(name = "Topics", description = "Manage DSA topics")
public class TopicController {

    private final TopicService topicService;

    @GetMapping
    @Operation(summary = "Get all topics, optionally filtered by category")
    public ResponseEntity<ApiResponse<List<TopicResponse>>> getAll(
            @RequestParam(required = false) Category category) {
        List<TopicResponse> topics = category != null
                ? topicService.getByCategory(category)
                : topicService.getAll();
        return ResponseEntity.ok(ApiResponse.success(topics));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get topic by ID")
    public ResponseEntity<ApiResponse<TopicResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(topicService.getById(id)));
    }

    @PostMapping
    @Operation(summary = "Create a new topic")
    public ResponseEntity<ApiResponse<TopicResponse>> create(@Valid @RequestBody TopicRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Topic created", topicService.create(request)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a topic")
    public ResponseEntity<ApiResponse<TopicResponse>> update(
            @PathVariable Long id, @Valid @RequestBody TopicRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Topic updated", topicService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a topic")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        topicService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Topic deleted", null));
    }
}
