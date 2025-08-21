package com.example.weatherapp.model;

import lombok.Data;

@Data
public class Forecast {
    private long dt; // Timestamp
    private double temperature;
    private String description;
}
