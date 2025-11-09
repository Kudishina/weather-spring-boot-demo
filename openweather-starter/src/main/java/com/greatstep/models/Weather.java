package com.greatstep.models;

/**
 * Weather conditions record describing current atmospheric state.
 * Contains human-readable descriptions of weather phenomena
 * as provided by the OpenWeatherMap API.
 */
public record Weather(
        /**
         * Main weather category (e.g., "Clouds", "Rain", "Clear")
         * Example: "Clouds", "Rain", "Snow"
         */
        String main,

        /**
         * Detailed weather description within the main category
         * Example: "scattered clouds", "light rain", "heavy snow"
         */
        String description
) {}