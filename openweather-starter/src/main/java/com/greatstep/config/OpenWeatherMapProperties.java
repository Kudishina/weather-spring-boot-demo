package com.greatstep.config;

import com.greatstep.enums.Units;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuration properties for OpenWeatherMap SDK.
 * Maps application properties with prefix 'openweather-starter' to Java object.
 *
 * These properties are used to configure API connections, caching behavior,
 * and SDK operational parameters.
 */
@ConfigurationProperties(prefix = "openweather-starter")
public class OpenWeatherMapProperties {

    /**
     * API key for authenticating with OpenWeatherMap service.
     * This is a required property for SDK operation.
     */
    private String apiKey;

    /**
     * Base host URL for OpenWeatherMap API.
     * Defaults to the official OpenWeatherMap API host if not specified.
     */
    private String host;

    /**
     * HTTP timeout in milliseconds for API requests.
     * Defines how long the SDK will wait for API responses.
     */
    private int timeout;

    /**
     * Cache Time-To-Live in minutes.
     * Determines how long weather data remains fresh in cache.
     * Default: 10 minutes as per SDK requirements.
     */
    private int cacheTtl;

    /**
     * Maximum number of cities to cache simultaneously.
     * When limit is reached, least recently used cities are evicted.
     * Default: 10 cities as per SDK requirements.
     */
    private int cacheSize;

    /**
     * Flag indicating whether to use the legacy API version.
     * When true, uses older API endpoints; when false, uses current endpoints.
     */
    private boolean useOldApi;

    /**
     * Measurement units for temperature and wind speed.
     * Supports metric, imperial, and standard units.
     */
    private Units units;

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public int getTimeout() {
        return timeout;
    }

    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public boolean isUseOldApi() {
        return useOldApi;
    }

    public void setUseOldApi(boolean useOldApi) {
        this.useOldApi = useOldApi;
    }

    public int getCacheTtl() {
        return cacheTtl;
    }

    public void setCacheTtl(int cacheTtl) {
        this.cacheTtl = cacheTtl;
    }

    public int getCacheSize() {
        return cacheSize;
    }

    public void setCacheSize(int cacheSize) {
        this.cacheSize = cacheSize;
    }

    public Units getUnits() {
        return units;
    }

    public void setUnits(Units units) {
        this.units = units;
    }
}
