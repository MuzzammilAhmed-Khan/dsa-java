package com.muzzammil.dsajava.controller;

import com.muzzammil.dsajava.dto.request.SolutionRequest;
import com.muzzammil.dsajava.dto.response.ApiResponse;
import com.muzzammil.dsajava.dto.response.SolutionResponse;
import com.muzzammil.dsajava.service.SolutionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/solutions")
@RequiredArgsConstructor
@Tag(name = "Solutions", description = "Manage solutions for problems")
public class SolutionController {

    private final SolutionService solutionService;

    @GetMapping("/problem/{problemId}")
    @Operation(summary = "Get solution for a specific problem")
    public ResponseEntity<ApiResponse<SolutionResponse>> getByProblemId(@PathVariable Long problemId) {
        return ResponseEntity.ok(ApiResponse.success(solutionService.getByProblemId(problemId)));
    }

    @PostMapping
    @Operation(summary = "Create or update a solution (upsert by problem ID)")
    public ResponseEntity<ApiResponse<SolutionResponse>> createOrUpdate(@Valid @RequestBody SolutionRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Solution saved", solutionService.createOrUpdate(request)));
    }

    @DeleteMapping("/problem/{problemId}")
    @Operation(summary = "Delete solution for a problem")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long problemId) {
        solutionService.delete(problemId);
        return ResponseEntity.ok(ApiResponse.success("Solution deleted", null));
    }
}
