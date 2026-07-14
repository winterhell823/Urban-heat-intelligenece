package com.isro.urbanheat.controller;

import com.isro.urbanheat.constants.AppConstants;
import com.isro.urbanheat.dto.request.HeatmapRequest;
import com.isro.urbanheat.dto.response.HeatmapResponse;
import com.isro.urbanheat.service.HeatmapService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(AppConstants.HEATMAPS_BASE)
@RequiredArgsConstructor
@Tag(name = "Heatmaps", description = "Urban heat stress map generation and retrieval")
public class HeatmapController {

    private final HeatmapService heatmapService;

    @GetMapping("/{cityId}/latest")
    public ResponseEntity<HeatmapResponse> getLatestHeatmap(@PathVariable Long cityId) {
        return ResponseEntity.ok(heatmapService.getLatestHeatmap(cityId));
    }

    @GetMapping("/{cityId}/history")
    public ResponseEntity<List<HeatmapResponse>> getHeatmapHistory(@PathVariable Long cityId) {
        return ResponseEntity.ok(heatmapService.getHeatmapHistory(cityId));
    }

    @PostMapping("/generate")
    public ResponseEntity<HeatmapResponse> generateHeatmap(@Valid @RequestBody HeatmapRequest request) {
        return ResponseEntity.ok(heatmapService.generateHeatmap(request.getCityId(), request.isForceRefresh()));
    }
}