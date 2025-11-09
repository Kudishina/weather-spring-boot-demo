package com.greatstep.models;

/**
 * Wind information record containing meteorological data.
 * Represents wind conditions at a specific location and time.
 * Used in weather data to provide wind-related information.
 */
public record Wind(
        /**
         * Wind speed in configured units
         * - Metric: meters per second
         * - Imperial: miles per hour
         * - Standard: meters per second
         * Example: 1.38, 5.2, 10.5
         */
        Double speed
) {}
