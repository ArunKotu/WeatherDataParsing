package com.weatherSercurin.WeatherSercurin.Service;

import com.weatherSercurin.WeatherSercurin.Model.WeatherParser;
import com.weatherSercurin.WeatherSercurin.Model.WeatherSummary;
import com.weatherSercurin.WeatherSercurin.Repository.WeatherJpaRepository;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {
    private final WeatherJpaRepository jpaRepository;
    private final WeatherParser parser;

    public WeatherService(WeatherJpaRepository jpaRepository, WeatherParser parser) {
        this.jpaRepository = jpaRepository;
        this.parser = parser;
    }
    public void insertWeatherData(InputStream inputStream) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        List<WeatherSummary> batch = new ArrayList<>();
        String line = reader.readLine();
        while ((line = reader.readLine() )!= null){
            WeatherSummary summary = parser.parse(line);
            if(summary != null){

            batch.add(summary);
            }
            if(batch.size()>=1000){
                jpaRepository.batchInsertWeather(batch);
                batch.clear();
            }
        }
        jpaRepository.batchInsertWeather(batch);
        reader.close();
    }

}
