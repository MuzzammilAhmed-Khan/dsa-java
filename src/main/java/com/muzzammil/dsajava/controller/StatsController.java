package com.muzzammil.dsajava.controller;

import com.muzzammil.dsajava.dto.response.ApiResponse;
import com.muzzammil.dsajava.dto.response.StatsResponse;
import com.muzzammil.dsajava.service.StatsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stats")
@RequiredArgsConstructor
@Tag(name = "Stats", description = "Overall DSA practice statistics")
public class StatsController {

    private final StatsService statsService;

    @GetMapping
    @Operation(summary = "Get overall practice stats — solved count, by topic, by difficulty")
    public ResponseEntity<ApiResponse<StatsResponse>> getStats() {
        return ResponseEntity.ok(ApiResponse.success(statsService.getStats()));
    }
}
