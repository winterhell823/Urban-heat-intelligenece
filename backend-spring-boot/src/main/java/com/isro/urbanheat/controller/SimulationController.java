package com.isro.urbanheat.controller;

import com.isro.urbanheat.constants.AppConstants;
import com.isro.urbanheat.dto.request.SimulationRequest;
import com.isro.urbanheat.dto.response.SimulationResponse;
import com.isro.urbanheat.service.SimulationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(AppConstants.SIMULATIONS_BASE)
@RequiredArgsConstructor
@Tag(name = "Simulations", description = "Cooling intervention scenario simulation")
public class SimulationController {

    private final SimulationService simulationService;

    @PostMapping("/run")
    public ResponseEntity<SimulationResponse> runSimulation(@Valid @RequestBody SimulationRequest request,
                                                            Authentication authentication) {
        Long userId = extractUserId(authentication);
        return ResponseEntity.ok(simulationService.runSimulation(userId, request));
    }

    @GetMapping("/{cityId}/history")
    public ResponseEntity<List<SimulationResponse>> getHistory(@PathVariable Long cityId) {
        return ResponseEntity.ok(simulationService.getSimulationHistory(cityId));
    }

    // Placeholder: in a full implementation, resolve the numeric user id from the
    // authenticated principal (e.g. via a custom UserDetails implementation or a
    // lookup against UserRepository by email/username).
    private Long extractUserId(Authentication authentication) {
        return 1L;
    }
}