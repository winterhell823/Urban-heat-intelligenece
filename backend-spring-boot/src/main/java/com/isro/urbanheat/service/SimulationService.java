package com.isro.urbanheat.service;

import com.isro.urbanheat.dto.request.SimulationRequest;
import com.isro.urbanheat.dto.response.SimulationResponse;

import java.util.List;

public interface SimulationService {

    SimulationResponse runSimulation(Long userId, SimulationRequest request);

    List<SimulationResponse> getSimulationHistory(Long cityId);
}