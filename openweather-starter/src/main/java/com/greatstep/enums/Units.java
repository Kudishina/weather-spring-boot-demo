package com.greatstep.enums;

/**
 * Measurement units for weather data.
 * Defines the unit system used for temperature, wind speed, and other measurements
 * in API responses and cached data.
 */
public enum Units {
    /**
     * Metric units (Celsius, meters/sec, meters)
     * - Temperature: Celsius
     * - Wind speed: meters per second
     * - Visibility: meters
     */
    METRIC,

    /**
     * Imperial units (Fahrenheit, miles/hour, miles)
     * - Temperature: Fahrenheit
     * - Wind speed: miles per hour
     * - Visibility: miles
     */
    IMPERIAL,

    /**
     * Standard units (Kelvin, meters/sec, meters)
     * - Temperature: Kelvin
     * - Wind speed: meters per second
     * - Visibility: meters
     */
    STANDARD
}