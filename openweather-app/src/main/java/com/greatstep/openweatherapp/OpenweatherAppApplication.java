package com.greatstep.openweatherapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Main application class for the OpenWeatherMap SDK demonstration application.
 *
 * This Spring Boot application serves as a demonstration and testing platform
 * for the OpenWeatherMap SDK functionality, showcasing:
 * - Weather data retrieval and caching
 * - Both ON_DEMAND and POLLING operation modes
 * - REST API endpoints for weather information
 * - Automatic cache management and refresh
 *
 * The application enables scheduling to support POLLING mode operation
 * where weather data is automatically refreshed at configured intervals.
 */
@EnableScheduling
@SpringBootApplication
public class OpenweatherAppApplication {

    /**
     * Main entry point for the Spring Boot application.
     * Launches the embedded web server and initializes all SDK components.
     *
     * @param args command line arguments passed to the application
     */
    public static void main(String[] args) {
        SpringApplication.run(OpenweatherAppApplication.class, args);
    }

}
