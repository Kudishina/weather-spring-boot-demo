package com.greatstep.models;

/**
 * Geographic coordinates record representing a location.
 * Used for storing and transferring latitude and longitude coordinates
 * in string format for maximum compatibility with various APIs.
 */
public record Geo(
        /**
         * Latitude coordinate of the location
         * Example: "40.7128", "-33.8688"
         */
        String lat,

        /**
         * Longitude coordinate of the location
         * Example: "-74.0060", "151.2093"
         */
        String lon
) {

}
