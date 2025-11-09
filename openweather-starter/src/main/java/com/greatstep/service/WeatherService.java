package com.greatstep.service;

import com.greatstep.client.OpenWeatherClient;
import com.greatstep.config.CacheConfig;
import com.greatstep.models.WeatherDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;

/**
 * Service class for weather data operations.
 * Provides methods to retrieve, cache, and manage weather information
 * for different cities using OpenWeatherMap API.
 */
public class WeatherService {

    private static final Logger logger = LoggerFactory.getLogger(WeatherService.class);

    /**
     * OpenWeatherMap client from the openweathermap-api library.
     * Handles API communication and data retrieval.
     */
    private final OpenWeatherClient client;

    /**
     * Constructs a new WeatherService with the specified OpenWeatherClient.
     *
     * @param client the OpenWeatherClient instance for API communication
     */
    public WeatherService(OpenWeatherClient client) {
        this.client = client;
    }

    /**
     * Retrieves weather data for the specified city.
     * Results are cached using city name as key with 10-minute TTL.
     *
     * @param city the name of the city to get weather data for
     * @param apiKey optional API key override (uses configured key if null)
     * @return WeatherDTO object containing comprehensive weather information
     */
    @Cacheable(
            value = CacheConfig.WEATHER_CACHE,
            keyGenerator = "cityKeyGenerator"
    )
    public WeatherDTO getTemperature(String city, String apiKey) {
        WeatherDTO weatherDTO = client.getCurrentTemp(city, apiKey);
        logger.info("WeatherDTO: {}", weatherDTO);
        return weatherDTO;
    }

    /**
     * Evicts cached weather data for a specific city.
     * Useful for forcing cache refresh for a particular location.
     *
     * @param cityName the name of the city to remove from cache
     */
    @CacheEvict(value = CacheConfig.WEATHER_CACHE, keyGenerator = "cityKeyGenerator")
    public void evictWeatherCache(String cityName) {
        logger.info("Weather data evicted from cache for city: {}", cityName);
    }

    /**
     * Evicts all cached weather data.
     * Clears the entire weather cache across all cities.
     */
    @CacheEvict(value = CacheConfig.WEATHER_CACHE, allEntries = true)
    public void evictAllWeatherCache() {
        logger.info("All weather cache cleared");
    }
}
