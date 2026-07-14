package com.isro.urbanheat.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.isro.urbanheat.client.PythonAIServiceClient;
import com.isro.urbanheat.dto.request.SimulationRequest;
import com.isro.urbanheat.dto.response.SimulationResponse;
import com.isro.urbanheat.entity.City;
import com.isro.urbanheat.entity.Simulation;
import com.isro.urbanheat.entity.User;
import com.isro.urbanheat.exception.ResourceNotFoundException;
import com.isro.urbanheat.mapper.SimulationMapper;
import com.isro.urbanheat.repository.CityRepository;
import com.isro.urbanheat.repository.SimulationRepository;
import com.isro.urbanheat.repository.UserRepository;
import com.isro.urbanheat.service.SimulationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SimulationServiceImpl implements SimulationService {

    private final SimulationRepository simulationRepository;
    private final CityRepository cityRepository;
    private final UserRepository userRepository;
    private final PythonAIServiceClient pythonAIServiceClient;
    private final SimulationMapper simulationMapper;
    private final ObjectMapper objectMapper;

    @Override
    public SimulationResponse runSimulation(Long userId, SimulationRequest request) {
        City city = cityRepository.findById(request.getCityId())
                .orElseThrow(() -> new ResourceNotFoundException("City not found with id: " + request.getCityId()));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Simulation simulation = Simulation.builder()
                .city(city)
                .requestedBy(user)
                .interventionType(request.getInterventionType())
                .parameters(toJson(request.getParameters()))
                .status("PENDING")
                .build();

        simulation = simulationRepository.save(simulation);

        try {
            Map<String, Object> result = pythonAIServiceClient.runSimulation(
                    request.getCityId(), request.getInterventionType(), request.getParameters());

            simulation.setBaselineLst(toDouble(result.get("baselineLst")));
            simulation.setProjectedLst(toDouble(result.get("projectedLst")));
            simulation.setEstimatedReduction(toDouble(result.get("estimatedReduction")));
            simulation.setStatus("COMPLETED");
            simulation.setCompletedAt(LocalDateTime.now());
        } catch (Exception ex) {
            simulation.setStatus("FAILED");
        }

        Simulation saved = simulationRepository.save(simulation);
        return simulationMapper.toResponse(saved);
    }

    @Override
    public List<SimulationResponse> getSimulationHistory(Long cityId) {
        return simulationRepository.findByCityIdOrderByCreatedAtDesc(cityId).stream()
                .map(simulationMapper::toResponse)
                .collect(Collectors.toList());
    }

    private String toJson(Map<String, Object> parameters) {
        try {
            return objectMapper.writeValueAsString(parameters);
        } catch (Exception e) {
            return "{}";
        }
    }

    private Double toDouble(Object value) {
        if (value == null) return null;
        if (value instanceof Number number) return number.doubleValue();
        try {
            return Double.parseDouble(value.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}