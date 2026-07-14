package com.isro.urbanheat.controller;

import com.isro.urbanheat.constants.AppConstants;
import com.isro.urbanheat.entity.Report;
import com.isro.urbanheat.service.ReportService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(AppConstants.REPORTS_BASE)
@RequiredArgsConstructor
@Tag(name = "Reports", description = "Downloadable heat analysis reports")
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/city/{cityId}")
    public ResponseEntity<List<Report>> getReportsForCity(@PathVariable Long cityId) {
        return ResponseEntity.ok(reportService.getReportsForCity(cityId));
    }

    @PostMapping("/generate")
    public ResponseEntity<Report> generateReport(@RequestParam Long cityId,
                                                 @RequestParam(defaultValue = "HEAT_ANALYSIS") String reportType,
                                                 Authentication authentication) {
        Long userId = extractUserId(authentication);
        return ResponseEntity.ok(reportService.generateReport(cityId, userId, reportType));
    }

    @GetMapping("/{reportId}/download-url")
    public ResponseEntity<Map<String, String>> getDownloadUrl(@PathVariable Long reportId) {
        return ResponseEntity.ok(Map.of("url", reportService.getDownloadUrl(reportId)));
    }

    private Long extractUserId(Authentication authentication) {
        return 1L; // resolved from authenticated principal in a full implementation
    }
}