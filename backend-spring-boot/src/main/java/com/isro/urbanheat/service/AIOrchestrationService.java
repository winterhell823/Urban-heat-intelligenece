package com.isro.urbanheat.service;

import com.isro.urbanheat.dto.response.DriverAnalysisResponse;
import com.isro.urbanheat.dto.response.LSTResponse;

/**
 * Orchestrates calls to the Python AI microservice and translates raw responses
 * into typed DTOs for the rest of the Spring Boot application.
 */
public interface AIOrchestrationService {

    LSTResponse requestLstPrediction(Long cityId);

    DriverAnalysisResponse requestDriverAnalysis(Long cityId);
}