package com.isro.urbanheat.controller;

import com.isro.urbanheat.constants.AppConstants;
import com.isro.urbanheat.dto.response.DriverAnalysisResponse;
import com.isro.urbanheat.dto.response.LSTResponse;
import com.isro.urbanheat.service.AIOrchestrationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(AppConstants.LST_BASE)
@RequiredArgsConstructor
@Tag(name = "LST Prediction", description = "Land Surface Temperature prediction and explainability")
public class LSTController {

    private final AIOrchestrationService aiOrchestrationService;

    @GetMapping("/{cityId}/predict")
    public ResponseEntity<LSTResponse> predictLst(@PathVariable Long cityId) {
        return ResponseEntity.ok(aiOrchestrationService.requestLstPrediction(cityId));
    }

    @GetMapping("/{cityId}/drivers")
    public ResponseEntity<DriverAnalysisResponse> getDriverAnalysis(@PathVariable Long cityId) {
        return ResponseEntity.ok(aiOrchestrationService.requestDriverAnalysis(cityId));
    }
}