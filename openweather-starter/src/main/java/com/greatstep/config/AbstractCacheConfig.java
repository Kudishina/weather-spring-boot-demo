package com.greatstep.config;

import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for cache key generation in the Weather SDK.
 * Provides a custom key generator for city-based caching strategies.
 *
 * This configuration is essential for implementing the caching requirements
 * of the SDK, ensuring efficient storage and retrieval of weather data
 * for up to 10 cities with 10-minute cache validity.
 *
 * The generator follows these rules:
 * - If the first method parameter is a String (city name), it converts it to lowercase
 * - If no valid city name parameter is found, returns "default" as fallback key
 *
 * Examples:
 * - For method parameter "London" → key: "london"
 * - For method parameter "New York" → key: "new york"
 */
@Configuration
public class AbstractCacheConfig {

    /**
     * Creates a custom KeyGenerator bean for generating cache keys based on city names.
     *
     * The generator extracts the city name from the first method parameter and
     * converts it to lowercase to ensure case-insensitive cache lookups.
     *
     * @return KeyGenerator that produces cache keys from city names in lowercase
     */
    @Bean
    public KeyGenerator cityKeyGenerator() {
        return (target, method, params) -> {
            if (params.length > 0 && params[0] instanceof String cityName) {
                return cityName.toLowerCase();
            }
            return "default";
        };
    }
}
