package com.example.weatherapp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "historical_weather")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistoricalWeather {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private Double latitude;
    private Double longitude;
    private String description;
    private Double temperature;
    private LocalDateTime timestamp;
}
