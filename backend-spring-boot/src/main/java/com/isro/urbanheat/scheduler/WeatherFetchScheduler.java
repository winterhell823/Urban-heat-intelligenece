package com.isro.urbanheat.scheduler;

import com.isro.urbanheat.entity.City;
import com.isro.urbanheat.repository.CityRepository;
import com.isro.urbanheat.service.WeatherService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class WeatherFetchScheduler {

    private final CityRepository cityRepository;
    private final WeatherService weatherService;

    // Pull fresh ERA5 + CPCB data for every tracked city every 30 minutes
    @Scheduled(fixedRateString = "${weather.refresh-interval-ms:1800000}")
    public void refreshAllCitiesWeather() {
        log.info("Starting scheduled weather refresh for all cities");
        for (City city : cityRepository.findAll()) {
            try {
                weatherService.refreshWeatherFromExternalSources(city.getId());
            } catch (Exception ex) {
                log.error("Failed to refresh weather for city {}: {}", city.getId(), ex.getMessage());
            }
        }
        log.info("Completed scheduled weather refresh");
    }
}