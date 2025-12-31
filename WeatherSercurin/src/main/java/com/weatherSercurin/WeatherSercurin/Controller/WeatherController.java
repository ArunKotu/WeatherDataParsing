package com.weatherSercurin.WeatherSercurin.Controller;

import com.weatherSercurin.WeatherSercurin.Model.WeatherSummary;
import com.weatherSercurin.WeatherSercurin.Service.WeatherService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {
    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }
    @PostMapping("/upload")
    public ResponseEntity<String> insertData(@RequestParam("file") MultipartFile file) throws IOException {
        if(file.isEmpty()) return new ResponseEntity<>("File Not Found", HttpStatus.BAD_REQUEST);
        weatherService.insertWeatherData(file.getInputStream());
        return new ResponseEntity<>("Inserted SucessFully!",HttpStatus.OK);

    }
}
