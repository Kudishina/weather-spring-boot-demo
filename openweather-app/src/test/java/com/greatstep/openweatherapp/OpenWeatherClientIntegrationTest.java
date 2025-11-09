package com.greatstep.openweatherapp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.greatstep.client.OpenWeatherClient;
import com.greatstep.enums.Units;
import com.greatstep.exception.CityNotFoundException;
import com.greatstep.exception.WeatherSDKException;
import com.greatstep.models.WeatherDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Integration tests for OpenWeatherClient with real API calls.
 */
@SpringBootTest
class OpenWeatherClientIntegrationTest {

    @Value("${openweather-starter.api-key}")
    private String apiKey;

    private OpenWeatherClient openWeatherClient;

    @BeforeEach
    void setUp() {
        openWeatherClient = new OpenWeatherClient(
                apiKey, 10, "https://api.openweathermap.org", true, Units.METRIC
        );
    }

    @Test
    void getCurrentTemp_ValidCity_ReturnsWeatherDTO() {
        // Given
        String cityName = "London";

        // When
        WeatherDTO result = openWeatherClient.getCurrentTemp(cityName, apiKey);

        // Then
        assertNotNull(result);
        assertEquals("London", result.name());
        assertNotNull(result.temperature());
        assertNotNull(result.temperature().temp());
        assertNotNull(result.weather());
        assertNotNull(result.weather().main());
    }

    @Test
    void getCurrentTemp_InvalidCity_ThrowsWeatherSDKException() {
        // Given
        String invalidCityName = "InvalidCityNameThatDoesNotExist123";

        // When & Then
        WeatherSDKException exception = assertThrows(WeatherSDKException.class, () ->
                openWeatherClient.getCurrentTemp(invalidCityName, apiKey));

        // Проверяем что внутри есть CityNotFoundException
        assertTrue(exception.getMessage().contains("Failed to get weather data for"));
        assertNotNull(exception.getCause());
        assertEquals("City not found: InvalidCityNameThatDoesNotExist123", exception.getCause().getMessage());
    }

    @Test
    void getCurrentTemp_InvalidApiKey_ThrowsWeatherSDKException() {
        // Given
        String cityName = "London";
        String invalidApiKey = "invalid_api_key_123";

        // When & Then
        WeatherSDKException exception = assertThrows(WeatherSDKException.class, () ->
                openWeatherClient.getCurrentTemp(cityName, invalidApiKey));

        assertTrue(exception.getMessage().contains("Failed to get weather data for"));
        assertNotNull(exception.getCause());
    }

    @Test
    void getCurrentTemp_ValidCityWithNullApiKey_UsesConfiguredKey() {
        // Given
        String cityName = "Paris";

        // When - pass null API key to use the configured one
        WeatherDTO result = openWeatherClient.getCurrentTemp(cityName, null);

        // Then
        assertNotNull(result);
        assertEquals("Paris", result.name());
        assertNotNull(result.temperature().temp());
    }

    @Test
    void getCurrentTemp_MultipleValidCities_ReturnDifferentData() {
        // Given
        String city1 = "London";
        String city2 = "Paris";

        // When
        WeatherDTO result1 = openWeatherClient.getCurrentTemp(city1, apiKey);
        WeatherDTO result2 = openWeatherClient.getCurrentTemp(city2, apiKey);

        // Then
        assertNotNull(result1);
        assertNotNull(result2);
        assertEquals("London", result1.name());
        assertEquals("Paris", result2.name());
        // Температура может быть разной в разных городах
        assertNotNull(result1.temperature().temp());
        assertNotNull(result2.temperature().temp());
    }
}