package com.muzzammil.dsajava.controller;

import com.muzzammil.dsajava.domain.enums.ProgressStatus;
import com.muzzammil.dsajava.dto.request.ProgressUpdateRequest;
import com.muzzammil.dsajava.dto.response.ApiResponse;
import com.muzzammil.dsajava.dto.response.ProgressResponse;
import com.muzzammil.dsajava.service.ProgressService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progress")
@RequiredArgsConstructor
@Tag(name = "Progress", description = "Track your problem-solving progress")
public class ProgressController {

    private final ProgressService progressService;

    @GetMapping
    @Operation(summary = "Get all progress records, optionally filtered by status")
    public ResponseEntity<ApiResponse<List<ProgressResponse>>> getAll(
            @RequestParam(required = false) ProgressStatus status) {
        List<ProgressResponse> list = status != null
                ? progressService.getByStatus(status)
                : progressService.getAll();
        return ResponseEntity.ok(ApiResponse.success(list));
    }

    @GetMapping("/revisit")
    @Operation(summary = "Get all problems flagged for revisit")
    public ResponseEntity<ApiResponse<List<ProgressResponse>>> getToRevisit() {
        return ResponseEntity.ok(ApiResponse.success(progressService.getToRevisit()));
    }

    @GetMapping("/problem/{problemId}")
    @Operation(summary = "Get progress for a specific problem")
    public ResponseEntity<ApiResponse<ProgressResponse>> getByProblemId(@PathVariable Long problemId) {
        return ResponseEntity.ok(ApiResponse.success(progressService.getByProblemId(problemId)));
    }

    @PutMapping("/problem/{problemId}")
    @Operation(summary = "Update progress for a problem (mark solved/attempted, add notes, flag revisit)")
    public ResponseEntity<ApiResponse<ProgressResponse>> update(
            @PathVariable Long problemId, @Valid @RequestBody ProgressUpdateRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Progress updated", progressService.update(problemId, request)));
    }
}
