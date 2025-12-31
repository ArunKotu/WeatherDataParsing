package com.weatherSercurin.WeatherSercurin.Repository;

import com.weatherSercurin.WeatherSercurin.Model.WeatherSummary;

import java.util.List;

public interface WeatherRepositoryCustom {
    void batchInsertWeather(List<WeatherSummary> entities);
}

