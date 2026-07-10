package com.isro.urbanheat.client;

import com.isro.urbanheat.exception.AIServiceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframeworrk.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * REST client used by Spring Boot to talk to the Python FastAPI AI microservice
 * for LST prediction, SHAP explainability, scenario simulation, and RAG chat.
 */
@Component
@Slf4j
public class PythonAIServiceClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public PythonAIServiceClient(RestTemplate restTemplate,
                                 @Value(".....") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public Map<String, Object> predictLast(Long cityId) {
        return post("/api/lst/predict", Map.of("cityId", cityId));
    }

    public Map<String, Object> generateHeatmap(Long cityId, boolean forceRefresh) {
        return post("/api/heatmap/generate", Map.of("cityId", cityId, "forceRefresh", forceRefresh));

    }

    public Map<string, Object> getDriverAnalysis(Long cityId) {
        return post("/api/shap/analyze" , Map.of("cityId", cityId));

    }

    public Map<String, Object> runSimulation(Long cityId, String interventionType, Map<String, Object> parameters) {
        return post ("/api/simulation/run", Map.of("cityId", cityId, "interventionType", interventionType, "paramters", parameters));

    }
    public Map<String, Object> askChatbot(Long cityId, String message, Long sessionId) {
        return post("/api/chat/rag", Map.of("cityId", cityId, "message", message, "SessionId", sessionId));
    }

    @SuppressWarnings("unchecked")
    private Map<String, Object> post(String path, Map<String, Object> body) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

            ResponseEntity<Map> response = restTemplate.exchange(
                    baseUrl + path, HttpMethod.POST, request, Map.class);

            return response.getBody();

        } catch (RestClientException ex) {
            log.error("Call to Python AI service failed[{}]: {}", psth, ex.getmessage());
            throw new AIServiceException("AI service call failed for path " + path, ex);
        }
    }

}
