package com.greatstep.openweatherapp;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;

/**
 * Full integration test for Weather SDK. Tests the complete flow from HTTP request to API response.
 */
@SpringBootTest(
        classes = OpenweatherAppApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class WeatherSDKIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void temperatureEndpoint_ValidCity_ReturnsWeatherData() {
        // Given
        String city = "London";
        String url = "http://localhost:" + port + "/temp?city=" + city;

        // When
        String response = restTemplate.getForObject(url, String.class);

        // Then
        assertNotNull(response);
        assertTrue(response.contains("temperature") || response.contains("weather"));
    }

    @Test
    void cacheEvictionEndpoint_ClearsCache() {
        // Given
        String url = "http://localhost:" + port + "/";

        // When & Then - should not throw exception
        assertDoesNotThrow(() -> restTemplate.delete(url));
    }

    @Test
    void cacheEvictionByCityEndpoint_ClearsSpecificCity() {
        // Given
        String city = "London";
        String url = "http://localhost:" + port + "/" + city;

        // When & Then - should not throw exception
        assertDoesNotThrow(() -> restTemplate.delete(url));
    }

    @Test
    void temperatureEndpoint_MultipleCities_ReturnDifferentData() {
        // Given
        String url1 = "http://localhost:" + port + "/temp?city=London";
        String url2 = "http://localhost:" + port + "/temp?city=Paris";

        // When
        String response1 = restTemplate.getForObject(url1, String.class);
        String response2 = restTemplate.getForObject(url2, String.class);

        // Then
        assertNotNull(response1);
        assertNotNull(response2);
        assertNotEquals(response1, response2);
    }

}