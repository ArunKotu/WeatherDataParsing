package com.weatherSercurin.WeatherSercurin.Repository;

import com.weatherSercurin.WeatherSercurin.Model.WeatherSummary;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

@Repository
public class WeatherJpaRepositoryImpl implements WeatherRepositoryCustom {
    private final JdbcTemplate template;

    public WeatherJpaRepositoryImpl(JdbcTemplate template) {
        this.template = template;
    }

    @Override
    public void batchInsertWeather(List<WeatherSummary> entities) {
        String sql = "INSERT INTO weather(date_time, temperature, humidity, heat_index, pressure) VALUES(?,?,?,?,?)";

        template.batchUpdate(sql, new BatchPreparedStatementSetter() {
            @Override
            public void setValues(PreparedStatement ps, int i) throws SQLException {
                WeatherSummary weatherSummary = entities.get(i);

                ps.setObject(1, weatherSummary.getLocalDateTime());
                ps.setObject(2, weatherSummary.getTemperature());
                ps.setObject(3, weatherSummary.getHumidity());
                ps.setObject(4, weatherSummary.getHeatIndex());
                ps.setObject(5, weatherSummary.getPressure());
            }

            @Override
            public int getBatchSize() {
                return entities.size();
            }
        });
    }
}