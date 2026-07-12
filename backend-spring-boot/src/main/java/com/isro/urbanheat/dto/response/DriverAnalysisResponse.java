package com.isro.urbanheat.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DriverAnalysisResponse {

    private Long cityId;
    private Double predictedLst;

    // feature name -> SHAP contribution value, e.g. {"ndvi": -1.2, "ndbi": 0.8}
    private Map<String, Double> shapValues;

    // human-readable, ranked explanation strings generated from SHAP output
    private List<String> topDrivers;
}