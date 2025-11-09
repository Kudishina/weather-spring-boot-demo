package com.greatstep.openweatherapp.controller;

import com.greatstep.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for testing OpenWeatherMap SDK functionality.
 * Provides endpoints to interact with weather data and cache management.
 * This controller demonstrates typical SDK usage patterns.
 */
@RestController
@RequiredArgsConstructor
public class TestController {

    private final WeatherService openWeatherService;

    /**
     * Retrieves current weather data for the specified city.
     * Uses cached data when available and fresh (based on TTL configuration).
     *
     * @param city the name of the city to get weather data for
     * @return WeatherDTO object containing comprehensive weather information
     * @example
     * GET /temp?city=London
     * Returns weather data for London
     */
    @GetMapping("/temp")
    public Object temperature(@RequestParam String city) {
        return openWeatherService.getTemperature(city, null);
    }

    /**
     * Clears all cached weather data.
     * Forces fresh API calls for subsequent weather requests.
     * Useful for testing cache behavior or refreshing all data.
     *
     * @example
     * DELETE /
     * Clears entire weather cache
     */
    @DeleteMapping("/")
    public void cleanAllCache() {
        openWeatherService.evictAllWeatherCache();
    }

    /**
     * Clears cached weather data for a specific city.
     * Forces fresh API call for the specified city on next request.
     *
     * @param cityName the name of the city to remove from cache
     * @example
     * DELETE /London
     * Clears cache only for London
     */
    @DeleteMapping("/{cityName}")
    public void cleanCacheByCityName(@PathVariable String cityName) {
        openWeatherService.evictWeatherCache(cityName);
    }
}
