package com.greatstep.config;

import com.greatstep.client.OpenWeatherClient;
import com.greatstep.service.WeatherService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Autoconfiguration class for OpenWeatherMap SDK.
 * Automatically configures and provides beans required for the Weather SDK functionality.
 *
 * This configuration is automatically activated when the SDK is included in a Spring Boot application
 * and provides default implementations unless custom beans are already defined.
 */
@Configuration
@EnableConfigurationProperties(OpenWeatherMapProperties.class)
public class OpenWeatherMapAutoConfiguration {

    /**
     * Creates a WeatherService bean if no custom implementation is provided.
     * Configures the service with API key, timeout, host, and other properties
     * from the application configuration.
     *
     * @param prop OpenWeatherMapProperties containing API configuration settings
     * @return configured WeatherService instance
     */
    @Bean
    @ConditionalOnMissingBean
    public WeatherService weatherService(OpenWeatherMapProperties prop) {
        return new WeatherService(new OpenWeatherClient(prop.getApiKey(), prop.getTimeout(), prop.getHost(),
                prop.isUseOldApi(), prop.getUnits()));
    }

//    @Bean
//    @ConditionalOnProperty(prefix = "openweather-starter", name = "mode", havingValue = "POLLING")
//    public WeatherPollingScheduler weatherPollingScheduler(OpenWeatherMapProperties prop, CacheManager cacheManager) {
//        return new WeatherPollingScheduler(prop, cacheManager, weatherService(prop));
//    }
}
