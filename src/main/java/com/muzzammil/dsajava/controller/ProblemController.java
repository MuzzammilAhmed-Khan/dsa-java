package com.muzzammil.dsajava.controller;

import com.muzzammil.dsajava.domain.enums.Difficulty;
import com.muzzammil.dsajava.domain.enums.ProgressStatus;
import com.muzzammil.dsajava.dto.request.ProblemRequest;
import com.muzzammil.dsajava.dto.response.ApiResponse;
import com.muzzammil.dsajava.dto.response.ProblemResponse;
import com.muzzammil.dsajava.service.ProblemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/problems")
@RequiredArgsConstructor
@Tag(name = "Problems", description = "Manage DSA problems")
public class ProblemController {

    private final ProblemService problemService;

    @GetMapping
    @Operation(summary = "Get problems, optionally filtered by topicId, difficulty, or status")
    public ResponseEntity<ApiResponse<List<ProblemResponse>>> getAll(
            @RequestParam(required = false) Long topicId,
            @RequestParam(required = false) Difficulty difficulty,
            @RequestParam(required = false) ProgressStatus status) {

        List<ProblemResponse> problems;
        if (topicId != null && difficulty != null) {
            problems = problemService.getByTopicAndDifficulty(topicId, difficulty);
        } else if (topicId != null) {
            problems = problemService.getByTopic(topicId);
        } else if (difficulty != null) {
            problems = problemService.getByDifficulty(difficulty);
        } else if (status != null) {
            problems = problemService.getByStatus(status);
        } else {
            problems = problemService.getAll();
        }
        return ResponseEntity.ok(ApiResponse.success(problems));
    }

    @GetMapping("/revisit")
    @Operation(summary = "Get problems flagged for revisit")
    public ResponseEntity<ApiResponse<List<ProblemResponse>>> getToRevisit() {
        return ResponseEntity.ok(ApiResponse.success(problemService.getToRevisit()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get problem by ID")
    public ResponseEntity<ApiResponse<ProblemResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(problemService.getById(id)));
    }

    @PostMapping
    @Operation(summary = "Add a new problem")
    public ResponseEntity<ApiResponse<ProblemResponse>> create(@Valid @RequestBody ProblemRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Problem added", problemService.create(request)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a problem")
    public ResponseEntity<ApiResponse<ProblemResponse>> update(
            @PathVariable Long id, @Valid @RequestBody ProblemRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Problem updated", problemService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a problem")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        problemService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Problem deleted", null));
    }
}
