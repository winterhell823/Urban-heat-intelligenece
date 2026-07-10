package com.isro.urbanheat.client;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * Client for the CPCB (Central Pollution Control Board) live weather/air data API.
 */

@Component
@Slf4j
public class CPCBApiClient {

    private final RestTemplate restTemplate;
    private final String baseurl;
    private final String apiKey;

    public CPCBApiClient(RestTemplate restTemplate,
                         @Value("...") String baseUrl,
                         @Value("....") String apiKey) {

        this.restTemplate = restTemplate;
        this.baseurl = baseUrl;
        this.apiKey = apiKey;
    }

    public Map<String, Object> fetchLiveweather(String stationId) {
        try {
            String url = baseUrl + "/live?stationId=" + stationId + "&apiKey=" + apiKey;
            return restTemplate.getForObject(url, Map.class);
        } catch (Exception ex) {
            log.error("CPCB API call failed for station {}: {}", stationId, ex.message());
            return Map.of();
        }
    }
}