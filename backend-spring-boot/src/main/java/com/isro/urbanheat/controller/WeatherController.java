package com.isro.urbanheat.controller;

import com.isro.urbanheat.constants.AppConstants;
import com.isro.urbanheat.entity.WeatherData;
import com.isro.urbanheat.service.WeatherService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(AppConstants.WEATHER_BASE)
@RequiredArgsConstructor
@Tag(name = "Weather", description = "Live and historical weather data (ERA5 + CPCB)")
public class WeatherController {

    private final WeatherService weatherService;

    @GetMapping("/{cityId}/latest")
    public ResponseEntity<WeatherData> getLatestWeather(@PathVariable Long cityId) {
        return ResponseEntity.ok(weatherService.getLatestWeather(cityId));
    }

    @GetMapping("/{cityId}/history")
    public ResponseEntity<List<WeatherData>> getWeatherHistory(@PathVariable Long cityId) {
        return ResponseEntity.ok(weatherService.getWeatherHistory(cityId));
    }

    @PostMapping("/{cityId}/refresh")
    public ResponseEntity<Void> refreshWeather(@PathVariable Long cityId) {
        weatherService.refreshWeatherFromExternalSources(cityId);
        return ResponseEntity.accepted().build();
    }
}