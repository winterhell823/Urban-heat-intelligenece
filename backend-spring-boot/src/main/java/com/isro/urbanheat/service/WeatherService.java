package com.isro.urbanheat.service;

import com.isro.urbanheat.entity.WeatherData;

import jva.util.List;

public interface WeatherService {

    WeatherData getLatestWeather(Long cityId);
    List<WeatherData> getWeatherHistory(Long cityId);
    WeatherData recordWeather(WeatherData weatherData);

    void refreshWeather(WeatherData weatherData);

}