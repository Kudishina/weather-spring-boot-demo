package com.greatstep.models;

/**
 * System information record containing astronomical data.
 * Represents sunrise and sunset times for a specific geographic location.
 * Used in weather data to provide daylight information.
 */
public record Sys(
        /**
         * Sunrise time in Unix timestamp format (seconds since UTC)
         * Example: 1675751262
         */
        Long sunrise,

        /**
         * Sunset time in Unix timestamp format (seconds since UTC)
         * Example: 1675787560
         */
        Long sunset
) {}
