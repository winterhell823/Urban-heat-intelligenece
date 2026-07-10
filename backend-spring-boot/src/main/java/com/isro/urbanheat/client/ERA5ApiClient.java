package com.isro.urbanheat.client;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * Client for the ERA5 (Copernicus Climate Data Store) reanalysis weather API.
 */
@Component
@Slf4j
public class ERA5ApiClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;
    private final String apiKey;

    public ERA5ApiClient(RestTemplate restTemplate,
                         @Value("${external-apis.era5.base-url}") String baseUrl,
                         @Value("${external-apis.era5.api-key}") String apiKey) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
    }

    public Map<String, Object> fetchReanalysisData(double lat, double lon) {
        try {
            String url = baseUrl + "/reanalysis?lat=" + lat + "&lon=" + lon + "&apiKey=" + apiKey;
            return restTemplate.getForObject(url, Map.class);
        } catch (Exception ex) {
            log.error("ERA5 API call failed for lat={}, lon={}: {}", lat, lon, ex.getMessage());
            return Map.of();
        }
    }
}