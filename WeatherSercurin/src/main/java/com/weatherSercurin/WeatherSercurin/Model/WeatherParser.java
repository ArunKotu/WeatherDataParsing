package com.weatherSercurin.WeatherSercurin.Model;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class WeatherParser {
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyMMdd-HH:mm");
    public WeatherSummary parse(String line){
        String[] data = line.split(",");
        LocalDateTime timeDate = LocalDateTime.parse(data[0].trim(),formatter);
        Double temparature = parseDouble(data[11]);
        Double humadity = parseDouble(data[6]);
        Double pressure = parseDouble(data[8]);
        Double heatIndex = parseDouble(data[5]);
        return new WeatherSummary(timeDate,temparature,humadity,heatIndex,pressure);

    }
    private Double parseDouble(String data){
        if (data == null) return null;
        data = data.trim();

        if (data.isEmpty() || data.equalsIgnoreCase("N/A") || data.equals("-9999") || data.equalsIgnoreCase("null")) {
            return null;
        }
        else {
            return Double.parseDouble(data);
        }
    }
    private Integer parseInteger(String data){
        if (data == null) return null;
        data = data.trim();
        if (data.isEmpty() || data.equalsIgnoreCase("N/A") || data.equals("-9999") || data.equalsIgnoreCase("null")) {
            return null;
        }
        else {
            return Integer.parseInt(data);
        }
    }
}
