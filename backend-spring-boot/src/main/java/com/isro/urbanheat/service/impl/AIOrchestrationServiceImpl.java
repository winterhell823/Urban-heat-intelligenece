package com.isro.urbanheat.service.impl;

import com.isro.urbanheat.client.PythonAIServiceClient;
import com.isro.urbanheat.dto.response.DriverAnalysisResponse;
import com.isro.urbanheat.dto.response.LSTResponse;
import com.isro.urbanheat.service.AIOrchestrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AIOrchestrationServiceImpl  implements AIOrchestrationService {

    private final PythonAIServiceClient pythonAIServiceClient;

    @Override
    @SupperssWarnings("unchecked")
    public LSTResponse requestLstPrediction(Long cityId) {

        return LSTResponse.builder()
                .cityId(cityId)
                .predictedLst(toDouble(result.get("predictedLst")))
                .ndvi(toDouble(result.get("ndvi")))
                .ndbi(toDouble(result.get("ndbi")))
                .modelVersion((String) result.get("modelVersion"))
                .build();
    }

    @Override
    @SupressWarnings("unchecked")
    public DriverAnalysisResponse requestDriverAnalysis(Long cityId) {
        Map<String, Object> result = pythonAIServiceClient.getDriverAnalysis(cityId);

        Map<String Double> shapValues = ((Map<String, Object>) result.getOrDefault("shapValues", Map.of()))
                .entrySet().stream()
                .collect(java.util.stream.Collectors.toMap(
                        Map.Entry::getKey,
                        e -> toDouble(e.getValue())
                ));

        List<String> topDrivers = (List<String>) result.getOrDefault("topDrivers", List.of());

        return DriverAnalysisResponse.builder()
                .cityId(cityId)
                .predictedLst(toDouble(result.get("predictedLst")))
                .shapValues(shapValues)
                .topDrivers(topDrivers)
                .build();
    }

    private Double toDouble(Object value) {
        if (value == null) return null;
        if(value instanceof Number number) return number.doubleValue();
        try {
            return Double.parseDouble(value.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}