package com.example.weatherapp.service;

import com.example.weatherapp.exception.CityNotFoundException;
import com.example.weatherapp.exception.WeatherServiceException;
import com.example.weatherapp.model.Weather;
import com.example.weatherapp.model.WeatherResponse;
import com.example.weatherapp.model.Forecast;
import com.example.weatherapp.model.ForecastResponse;
import com.example.weatherapp.model.Alert;
import com.example.weatherapp.model.OneCallResponse;
import com.example.weatherapp.model.HistoricalWeather;
import com.example.weatherapp.repository.HistoricalWeatherRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.cache.annotation.Cacheable;

@Service
public class WeatherService {

    private final WebClient webClient;
    private final HistoricalWeatherRepository historicalWeatherRepository;

    @Value("${openweathermap.api.key}")
    private String apiKey;

    public WeatherService(WebClient.Builder webClientBuilder, HistoricalWeatherRepository historicalWeatherRepository) {
        this.webClient = webClientBuilder.baseUrl("https://api.openweathermap.org/data/2.5").build();
        this.historicalWeatherRepository = historicalWeatherRepository;
    }

    @Cacheable(value = "weather", key = "#city")
    public Mono<Weather> getWeather(String city) {
        return this.webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/weather")
                        .queryParam("q", city)
                        .queryParam("appid", apiKey)
                        .build())
                .retrieve()
                .onStatus(status -> status.is4xxClientError(),
                        response -> response.bodyToMono(String.class).map(WeatherServiceException::new))
                .onStatus(status -> status.is5xxServerError(),
                        response -> response.bodyToMono(String.class).map(WeatherServiceException::new))
                .bodyToMono(WeatherResponse.class)
                .map(response -> {
                    Weather weather = convertToWeather(response);
                    saveHistoricalWeather(city, null, null, weather); // Save historical data
                    return weather;
                });
    }

    @Cacheable(value = "weather", key = "#lat + '-' + #lon")
    public Mono<Weather> getWeatherByCoordinates(double lat, double lon) {
        return this.webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/weather")
                        .queryParam("lat", lat)
                        .queryParam("lon", lon)
                        .queryParam("appid", apiKey)
                        .build())
                .retrieve()
                .onStatus(HttpStatus.NOT_FOUND::equals,
                        response -> response.bodyToMono(String.class).map(CityNotFoundException::new))
                .onStatus(status -> status.is4xxClientError(),
                        response -> response.bodyToMono(String.class).map(WeatherServiceException::new))
                .onStatus(status -> status.is5xxServerError(),
                        response -> response.bodyToMono(String.class).map(WeatherServiceException::new))
                .bodyToMono(WeatherResponse.class)
                .map(response -> {
                    Weather weather = convertToWeather(response);
                    saveHistoricalWeather(null, lat, lon, weather); // Save historical data
                    return weather;
                });
    }

    @Cacheable(value = "forecast", key = "#city")
    public Mono<List<Forecast>> getForecast(String city) {
        return this.webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/forecast")
                        .queryParam("q", city)
                        .queryParam("appid", apiKey)
                        .build())
                .retrieve()
                .onStatus(HttpStatus.NOT_FOUND::equals,
                        response -> response.bodyToMono(String.class).map(CityNotFoundException::new))
                .onStatus(status -> status.is4xxClientError(),
                        response -> response.bodyToMono(String.class).map(WeatherServiceException::new))
                .onStatus(status -> status.is5xxServerError(),
                        response -> response.bodyToMono(String.class).map(WeatherServiceException::new))
                .bodyToMono(ForecastResponse.class)
                .map(this::convertToForecastList);
    }

    @Cacheable(value = "alerts", key = "#lat + '-' + #lon")
    public Mono<List<Alert>> getAlerts(double lat, double lon) {
        return this.webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/onecall")
                        .queryParam("lat", lat)
                        .queryParam("lon", lon)
                        .queryParam("exclude", "current,minutely,hourly,daily") // Exclude other data to get only alerts
                        .queryParam("appid", apiKey)
                        .build())
                .retrieve()
                .onStatus(status -> status.is4xxClientError(),
                        response -> response.bodyToMono(String.class).map(WeatherServiceException::new))
                .onStatus(status -> status.is5xxServerError(),
                        response -> response.bodyToMono(String.class).map(WeatherServiceException::new))
                .bodyToMono(OneCallResponse.class)
                .map(response -> response.getAlerts() != null ? response.getAlerts() : List.of());
    }

    private Weather convertToWeather(WeatherResponse response) {
        Weather weather = new Weather();
        if (response.getWeather() != null && !response.getWeather().isEmpty()) {
            weather.setDescription(response.getWeather().get(0).getDescription());
        }
        if (response.getMain() != null) {
            // OpenWeatherMap returns temperature in Kelvin, convert to Celsius for now
            weather.setTemperature(response.getMain().getTemperature() - 273.15);
        }
        return weather;
    }

    private List<Forecast> convertToForecastList(ForecastResponse response) {
        return response.getList().stream()
                .map(item -> {
                    Forecast forecast = new Forecast();
                    forecast.setDt(item.getDt());
                    if (item.getMain() != null) {
                        forecast.setTemperature(item.getMain().getTemperature() - 273.15); // Kelvin to Celsius
                    }
                    if (item.getWeather() != null && !item.getWeather().isEmpty()) {
                        forecast.setDescription(item.getWeather().get(0).getDescription());
                    }
                    return forecast;
                })
                .collect(Collectors.toList());
    }

    private void saveHistoricalWeather(String city, Double lat, Double lon, Weather weather) {
        HistoricalWeather historicalWeather = new HistoricalWeather();
        historicalWeather.setCity(city);
        historicalWeather.setLatitude(lat);
        historicalWeather.setLongitude(lon);
        historicalWeather.setDescription(weather.getDescription());
        historicalWeather.setTemperature(weather.getTemperature());
        historicalWeather.setTimestamp(LocalDateTime.now());
        historicalWeatherRepository.save(historicalWeather);
    }

    public List<HistoricalWeather> getHistoricalWeatherByCity(String city, LocalDateTime start, LocalDateTime end) {
        return historicalWeatherRepository.findByCityAndTimestampBetween(city, start, end);
    }

    public List<HistoricalWeather> getHistoricalWeatherByCoordinates(Double lat, Double lon, LocalDateTime start, LocalDateTime end) {
        return historicalWeatherRepository.findByLatitudeAndLongitudeAndTimestampBetween(lat, lon, start, end);
    }
}
