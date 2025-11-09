package com.greatstep.config;
import com.greatstep.service.WeatherService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCache;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import java.util.concurrent.ConcurrentMap;

/**
 * Cache configuration for the Weather SDK in POLLING mode.
 * This configuration is only activated when the property 'openweather-starter.mode'
 * is set to 'POLLING' in the application configuration.
 *
 * Provides automatic cache refresh functionality to maintain up-to-date weather data
 * for all cached cities, ensuring zero-latency responses for client requests.
 *
 * The cache is automatically refreshed every 10 minutes for all stored cities.
 */
@ConditionalOnProperty(prefix = "openweather-starter", name = "mode", havingValue = "POLLING")
@Configuration
@EnableCaching
@EnableScheduling
public class CacheConfigPolling {

    /**
     * Name of the cache used for storing weather data.
     */
    public static final String WEATHER_CACHE = "weatherCache";

    /**
     * Logger for tracking cache operations and errors.
     */
    private static final Logger logger = LoggerFactory.getLogger(CacheConfigPolling.class);

    /**
     * Weather service used for refreshing cached weather data.
     */
    private final WeatherService weatherService;

    /**
     * Constructs a new CacheConfigPolling with the required WeatherService dependency.
     *
     * @param weatherService the weather service used for cache refresh operations
     */
    public CacheConfigPolling(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    /**
     * Creates and returns a CacheManager bean for weather data storage.
     * Uses ConcurrentMapCacheManager with the predefined WEATHER_CACHE name.
     *
     * @return configured CacheManager instance
     */
    @Bean
    public CacheManager cacheManager() {
        return new ConcurrentMapCacheManager(WEATHER_CACHE);
    }

    /**
     * Scheduled task that automatically refreshes all cached weather data
     * every 10 minutes to ensure data freshness in POLLING mode.
     *
     * The method:
     * - Iterates through all cached city names
     * - Evicts the existing cache entry for each city
     * - Fetches fresh weather data from the API
     * - Logs successful refreshes and any errors encountered
     *
     * This ensures that cached weather data is never older than 10 minutes
     * and provides zero-latency responses to client requests.
     */
    @Scheduled(fixedRate = 10 * 60 * 1000)
    public void refreshCacheBeforeExpiry() {
        Cache cache = cacheManager().getCache(WEATHER_CACHE);
        if (cache instanceof ConcurrentMapCache) {
            ConcurrentMap<Object, Object> nativeCache =
                    ((ConcurrentMapCache) cache).getNativeCache();

            nativeCache.keySet().forEach(key -> {
                if (key instanceof String cityName) {
                    try {
                        weatherService.evictWeatherCache(cityName);
                        weatherService.getTemperature(cityName, null);
                        logger.info("Pre-warmed cache for: {}", cityName);
                    } catch (Exception e) {
                        logger.error("Failed to pre-warm cache for: {}", cityName);
                    }
                }
            });
        }
    }
}

