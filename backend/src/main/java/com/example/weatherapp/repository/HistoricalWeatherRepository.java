package com.example.weatherapp.repository;

import com.example.weatherapp.model.HistoricalWeather;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface HistoricalWeatherRepository extends JpaRepository<HistoricalWeather, Long> {
    List<HistoricalWeather> findByCityAndTimestampBetween(String city, LocalDateTime start, LocalDateTime end);
    List<HistoricalWeather> findByLatitudeAndLongitudeAndTimestampBetween(Double latitude, Double longitude, LocalDateTime start, LocalDateTime end);
}
