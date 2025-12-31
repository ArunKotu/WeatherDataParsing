package com.weatherSercurin.WeatherSercurin.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
@Entity
@Table(name="weather")
public class WeatherSummary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime localDateTime;
    private Double temperature;
    private Double humidity;

    public WeatherSummary(LocalDateTime localDateTime, Double temperature, Double humidity, Double heatIndex, Double pressure) {
        this.localDateTime = localDateTime;
        this.temperature = temperature;
        this.humidity = humidity;
        this.heatIndex = heatIndex;
        this.pressure = pressure;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Double getHumidity() {
        return humidity;
    }

    public void setHumidity(Double humidity) {
        this.humidity = humidity;
    }

    public Double getHeatIndex() {
        return heatIndex;
    }

    public void setHeatIndex(Double heatIndex) {
        this.heatIndex = heatIndex;
    }

    public Double getPressure() {
        return pressure;
    }

    public void setPressure(Double pressure) {
        this.pressure = pressure;
    }

    private Double heatIndex;
    private Double pressure;
}
