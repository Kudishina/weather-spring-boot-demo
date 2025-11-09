package com.greatstep.config;

import java.util.concurrent.TimeUnit;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.lang.NonNull;

/**
 * Cache configuration for the Weather SDK in ON_DEMAND mode.
 * This configuration is only activated when the property 'openweather-starter.mode'
 * is set to 'ON_DEMAND' in the application configuration.
 *
 * Configures a cache manager with specific TTL (Time To Live) and maximum size
 * limits to meet the SDK requirements of caching weather data for up to 10 cities
 * with 10-minute freshness guarantee.
 *
 * The cache uses ConcurrentMapCacheManager with Guava cache builder for
 * efficient in-memory storage and automatic eviction of expired entries.
 */
@ConditionalOnProperty(prefix = "openweather-starter", name = "mode", havingValue = "ON_DEMAND")
@Configuration
@EnableCaching
public class CacheConfig {

    /**
     * Name of the cache used for storing weather data.
     */
    public static final String WEATHER_CACHE = "weatherCache";

    /**
     * Creates and configures the CacheManager bean for weather data caching.
     *
     * The cache is configured with:
     * - Time-based expiration: entries expire after the configured TTL (default: 10 minutes)
     * - Size limitation: maximum number of cached cities (default: 10)
     * - Automatic eviction: old entries are removed when limits are reached
     *
     * @param props OpenWeatherMapProperties containing cache configuration settings
     * @return Configured CacheManager instance for weather data
     */
    @Bean
    public CacheManager cacheManager(OpenWeatherMapProperties props) {
        return new ConcurrentMapCacheManager(WEATHER_CACHE) {
            @Override
            protected org.springframework.cache.concurrent.ConcurrentMapCache createConcurrentMapCache(
                    @NonNull String name) {
                return new org.springframework.cache.concurrent.ConcurrentMapCache(
                        name,
                        com.google.common.cache.CacheBuilder.newBuilder()
                                .expireAfterWrite(props.getCacheTtl(), TimeUnit.MINUTES)
                                .maximumSize(props.getCacheSize())
                                .build().asMap(),
                        false
                );
            }
        };
    }

}

