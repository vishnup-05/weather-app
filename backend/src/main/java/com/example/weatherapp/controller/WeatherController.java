package com.example.weatherapp.controller;

import com.example.weatherapp.exception.CityNotFoundException;
import com.example.weatherapp.exception.WeatherServiceException;
import com.example.weatherapp.model.Weather;
import com.example.weatherapp.model.Forecast;
import com.example.weatherapp.model.Alert;
import com.example.weatherapp.model.HistoricalWeather;
import com.example.weatherapp.service.WeatherService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

@RestController
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/weather")
    public Mono<Weather> getWeather(@RequestParam String city) {
        return weatherService.getWeather(city);
    }

    @GetMapping("/weather/coordinates")
    public Mono<Weather> getWeatherByCoordinates(@RequestParam double lat, @RequestParam double lon) {
        return weatherService.getWeatherByCoordinates(lat, lon);
    }

    @GetMapping("/weather/forecast")
    public Mono<List<Forecast>> getForecast(@RequestParam String city) {
        return weatherService.getForecast(city);
    }

    @GetMapping("/weather/alerts")
    public Mono<List<Alert>> getAlerts(@RequestParam double lat, @RequestParam double lon) {
        return weatherService.getAlerts(lat, lon);
    }

    @GetMapping("/weather/history/city")
    public ResponseEntity<List<HistoricalWeather>> getHistoricalWeatherByCity(
            @RequestParam String city,
            @RequestParam String startDate,
            @RequestParam String endDate) {
        LocalDateTime start = LocalDateTime.parse(startDate);
        LocalDateTime end = LocalDateTime.parse(endDate);
        List<HistoricalWeather> history = weatherService.getHistoricalWeatherByCity(city, start, end);
        return ResponseEntity.ok(history);
    }

    @GetMapping("/weather/history/coordinates")
    public ResponseEntity<List<HistoricalWeather>> getHistoricalWeatherByCoordinates(
            @RequestParam double lat,
            @RequestParam double lon,
            @RequestParam String startDate,
            @RequestParam String endDate) {
        LocalDateTime start = LocalDateTime.parse(startDate);
        LocalDateTime end = LocalDateTime.parse(endDate);
        List<HistoricalWeather> history = weatherService.getHistoricalWeatherByCoordinates(lat, lon, start, end);
        return ResponseEntity.ok(history);
    }

    @ExceptionHandler(CityNotFoundException.class)
    public ResponseEntity<String> handleCityNotFoundException(CityNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    @ExceptionHandler(WeatherServiceException.class)
    public ResponseEntity<String> handleWeatherServiceException(WeatherServiceException ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error fetching weather data: " + ex.getMessage());
    }
}
