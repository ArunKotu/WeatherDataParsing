package com.weatherSercurin.WeatherSercurin.Repository;

import com.weatherSercurin.WeatherSercurin.Model.WeatherSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WeatherJpaRepository extends JpaRepository<WeatherSummary,Long>,WeatherRepositoryCustom {
}
