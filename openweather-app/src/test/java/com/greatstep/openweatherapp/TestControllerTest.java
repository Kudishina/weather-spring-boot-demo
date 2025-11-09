package com.greatstep.openweatherapp;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.greatstep.models.WeatherDTO;
import com.greatstep.openweatherapp.controller.TestController;
import com.greatstep.service.WeatherService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TestControllerTest {

    @Mock
    private WeatherService weatherService;

    @InjectMocks
    private TestController testController;

    @Test
    void temperature_ValidCity_ReturnsWeatherDTO() {
        // Given
        String city = "London";
        WeatherDTO expectedWeather = mock(WeatherDTO.class);
        when(weatherService.getTemperature(city, null)).thenReturn(expectedWeather);

        // When
        Object result = testController.temperature(city);

        // Then
        assertNotNull(result);
        assertEquals(expectedWeather, result);
        verify(weatherService).getTemperature(city, null);
    }

    @Test
    void cleanAllCache_CallsService() {
        // When
        testController.cleanAllCache();

        // Then
        verify(weatherService).evictAllWeatherCache();
    }

    @Test
    void cleanCacheByCityName_CallsService() {
        // Given
        String cityName = "London";

        // When
        testController.cleanCacheByCityName(cityName);

        // Then
        verify(weatherService).evictWeatherCache(cityName);
    }

    @Test
    void cleanCacheByCityName_NullCity_ExecutesWithoutError() {
        // When & Then
        assertDoesNotThrow(() -> testController.cleanCacheByCityName(null));
        verify(weatherService).evictWeatherCache(null);
    }
}
