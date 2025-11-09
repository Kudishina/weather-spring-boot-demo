package com.greatstep.models;

/**
 * Standardized Weather Data Transfer Object for the SDK.
 * Represents the complete weather information in a unified format
 * regardless of the underlying API version used.
 * This is the main object returned to SDK users.
 */
public record WeatherDTO(
        /**
         * Weather conditions description
         */
        Weather weather,

        /**
         * Temperature measurements in configured units
         */
        Temperature temperature,

        /**
         * Visibility in meters
         */
        Integer visibility,

        /**
         * Wind speed and direction information
         */
        Wind wind,

        /**
         * Data calculation time, Unix timestamp UTC
         */
        Long datetime,

        /**
         * System information including sunrise/sunset
         */
        Sys sys,

        /**
         * Timezone shift in seconds from UTC
         */
        Integer timezone,

        /**
         * City name
         */
        String name
) {

    /**
     * Nested record representing temperature measurements.
     * Contains both actual temperature and perceived temperature.
     */
    public record Temperature(
            /**
             * Actual temperature in configured units
             */
            Double temp,

            /**
             * Human perception of temperature (feels-like) in configured units
             */
            Double feels_like
    ) {

    }
}


