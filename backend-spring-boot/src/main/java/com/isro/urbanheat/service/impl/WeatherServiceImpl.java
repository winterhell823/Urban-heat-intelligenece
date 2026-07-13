package com.isro.urbanheat.service.impl;

import com.isro.urbanheat.client.CPCBApiClient;
import com.isro.urbanheat.client.ERA5ApiClient;
import com.isro.urbanheat.constants.AppConstants;
import com.isro.urbanheat.entity.City;
import com.isro.urbanheat.entity.WeatherData;
import com.isro.urbanheat.exception.ResourceNotFoundException;
import com.isro.urbanheat.repository.CityRepository;
import com.isro.urbanheat.repository.WeatherDataRepository;
import com.isro.urbanheat.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class WeatherServiceImpl implements WeatherService {

    private final WeatherDataRepository weatherDataRepository;
    private final CityRepository cityRepository;
    private final CPCBApiClient cpcbApiClient;
    private final ERA5ApiClient era5ApiClient;

    @Override
    @Cacheable(value = AppConstants.CACHE_WEATHER, key = "#cityId")
    public WeatherData getLatestWeather(Long cityId) {
        return weatherDataRepository.findLatestByCityId(cityId)
                .orElseThrow(() -> new ResourceNotFoundException("No weather data found for city id: " + cityId));
    }

    @Override
    public List<WeatherData> getWeatherHistory(Long cityId) {
        return weatherDataRepository.findByCityIdOrderByRecordedAtDesc(cityId);
    }

    @Override
    @CacheEvict(value = AppConstants.CACHE_WEATHER, key = "#weatherData.city.id")
    public WeatherData recordWeather(WeatherData weatherData) {
        return weatherDataRepository.save(weatherData);
    }

    @Override
    @CacheEvict(value = AppConstants.CACHE_WEATHER, key = "#cityId")
    public void refreshWeatherFromExternalSources(Long cityId) {
        City city = cityRepository.findById(cityId)
                .orElseThrow(() -> new ResourceNotFoundException("City not found with id: " + cityId));

        Map<String, Object> cpcbData = cpcbApiClient.fetchLiveWeather(String.valueOf(cityId));

        double lat = city.getCentroid() != null ? city.getCentroid().getY() : 0.0;
        double lon = city.getCentroid() != null ? city.getCentroid().getX() : 0.0;
        Map<String, Object> era5Data = era5ApiClient.fetchReanalysisData(lat, lon);

        WeatherData cpcbEntry = WeatherData.builder()
                .city(city)
                .source(AppConstants.SOURCE_CPCB)
                .airTemperature(toDouble(cpcbData.get("temperature")))
                .humidity(toDouble(cpcbData.get("humidity")))
                .windSpeed(toDouble(cpcbData.get("windSpeed")))
                .recordedAt(LocalDateTime.now())
                .build();

        WeatherData era5Entry = WeatherData.builder()
                .city(city)
                .source(AppConstants.SOURCE_ERA5)
                .airTemperature(toDouble(era5Data.get("airTemperature")))
                .humidity(toDouble(era5Data.get("humidity")))
                .windSpeed(toDouble(era5Data.get("windSpeed")))
                .solarRadiation(toDouble(era5Data.get("solarRadiation")))
                .recordedAt(LocalDateTime.now())
                .build();

        weatherDataRepository.save(cpcbEntry);
        weatherDataRepository.save(era5Entry);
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
