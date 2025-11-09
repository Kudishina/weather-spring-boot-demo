package com.greatstep.client;

import static com.greatstep.mapper.WeatherMapper.toWeatherDTO;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.greatstep.enums.Units;
import com.greatstep.exception.ApiRateLimitException;
import com.greatstep.exception.CityNotFoundException;
import com.greatstep.exception.InvalidApiKeyException;
import com.greatstep.exception.WeatherSDKException;
import com.greatstep.models.Geo;
import com.greatstep.models.WeatherDTO;
import com.greatstep.models.actual.WeatherDto30;
import com.greatstep.models.old.WeatherDto25;
import jakarta.annotation.Nullable;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;

/**
 * HTTP client for communicating with OpenWeatherMap API.
 * Handles API requests, responses, and delegates mapping to specialized mapper.
 * Supports both API version 2.5 (legacy) and 3.0 (current) with automatic fallback.
 */
public class OpenWeatherClient {

    private static final String DATA_2_5_WEATHER = "/data/2.5/weather";
    private static final String GEO = "/geo/1.0/direct";
    private static final String DATA_3_0_WEATHER = "/data/3.0/onecall";

    private final boolean useOldApi;
    private final String host;
    private final Units units;
    private final HttpClient httpClient;
    private final String apiKey;
    private final ObjectMapper objectMapper;

    /**
     * Creates a new OpenWeatherClient instance with the specified configuration.
     *
     * @param apiKey the API key for OpenWeatherMap authentication
     * @param timeout connection and request timeout in seconds
     * @param host the base host URL for API endpoints
     * @param useOldApi whether to use legacy API version 2.5
     * @param units the measurement units for temperature and wind speed
     * @throws IllegalArgumentException if apiKey is null or empty
     */
    public OpenWeatherClient(String apiKey, int timeout, String host, boolean useOldApi, Units units) {
        this.apiKey = apiKey;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(timeout))
                .build();
        this.useOldApi = useOldApi;
        this.units = units;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        this.host = host;
    }

    /**
     * Retrieves current weather data for the specified city from OpenWeatherMap API.
     * Uses either legacy API 2.5 or current API 3.0 based on configuration.
     *
     * @param cityName the name of the city to get weather data for
     * @param apiKey optional API key override (uses configured key if null)
     * @return standardized WeatherDTO object containing weather information
     * @throws WeatherSDKException if any error occurs during API communication
     * @throws CityNotFoundException if the specified city is not found (HTTP 404)
     * @throws InvalidApiKeyException if the API key is invalid (HTTP 401)
     * @throws ApiRateLimitException if API rate limit is exceeded (HTTP 429)
     * @throws IllegalArgumentException if cityName is null or empty
     */
    public WeatherDTO getCurrentTemp(String cityName, String apiKey) {
        if (useOldApi) {
            return getWeatherOldApi(cityName, apiKey, units);
        }
        return getWeatherActualApi(cityName, apiKey, units);
    }

    /**
     * Retrieves weather data using the current API version 3.0.
     * First obtains geographic coordinates for the city, then fetches weather data.
     */
    private WeatherDTO getWeatherActualApi(String cityName, String apiKey, Units units) {
        try {
            Geo geo = getGeo(cityName, apiKey);
            String url = buildUrl30(geo.lat(), geo.lon(), units, apiKey);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            WeatherDto30 weatherDto30 = handleResponse(response, cityName, WeatherDto30.class);
            return toWeatherDTO(weatherDto30, cityName);

        } catch (Exception e) {
            throw new WeatherSDKException("Failed to get weather data for: " + cityName, e);
        }
    }

    /**
     * Retrieves geographic coordinates (latitude/longitude) for a city name.
     */
    private Geo getGeo(String cityName, String apiKey) {
        try {
            String url = buildGeoUrl(cityName, apiKey);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            return handleResponseList(response, cityName, Geo.class).getFirst();

        } catch (Exception e) {
            throw new WeatherSDKException("Failed to get weather data for: " + cityName, e);
        }
    }

    /**
     * Retrieves weather data using the legacy API version 2.5.
     */
    public WeatherDTO getWeatherOldApi(String cityName, String apiKey, Units units) {
        try {
            String url = buildUrl25(cityName, units, apiKey);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            WeatherDto25 weatherDto25 = handleResponse(response, cityName, WeatherDto25.class);
            return toWeatherDTO(weatherDto25);

        } catch (Exception e) {
            throw new WeatherSDKException("Failed to get weather data for: " + cityName, e);
        }
    }

    /**
     * Builds URL for API version 2.5 weather endpoint.
     * Uses provided API key or falls back to configured key if null/blank.
     */
    private String buildUrl25(String cityName, Units units, @Nullable String apiKey) {
        if (apiKey == null || apiKey.isBlank()) {
            return String.format("%s?q=%s&appid=%s&units=%s", host + DATA_2_5_WEATHER, cityName, this.apiKey,
                    units.name());
        }
        return String.format("%s?q=%s&appid=%s&units=%s", host + DATA_2_5_WEATHER, cityName, apiKey, units.name());
    }

    /**
     * Builds URL for API version 3.0 weather endpoint using coordinates.
     * Uses provided API key or falls back to configured key if null/blank.
     */
    private String buildUrl30(String lat, String lon, Units units, @Nullable String apiKey) {
        if (apiKey == null || apiKey.isBlank()) {
            return String.format("%s?lat=%s&lon=%s&appid=%s&units=%s", host + DATA_3_0_WEATHER, lat, lon, this.apiKey,
                    units.name());
        }
        return String.format("%s?lat=%s&lon=%s&appid=%s&units=%s", host + DATA_3_0_WEATHER, lat, lon, apiKey,
                units.name());
    }

    /**
     * Builds URL for geocoding API endpoint to convert city name to coordinates.
     * Uses provided API key or falls back to configured key if null/blank.
     */
    private String buildGeoUrl(String cityName, @Nullable String apiKey) {
        if (apiKey == null || apiKey.isBlank()) {
            return String.format("%s?q=%s&appid=%s&limit=1", host + GEO, cityName, this.apiKey);
        }
        return String.format("%s?q=%s&appid=%s&limit=1", host + GEO, cityName, apiKey);
    }

    /**
     * Handles HTTP response for single-object endpoints.
     * Validates status code and maps response to specified class.
     */
    private <T> T handleResponse(HttpResponse<String> response, String cityName, Class<T> responseClass)
            throws WeatherSDKException {
        int statusCode = response.statusCode();
        String responseBody = response.body();

        if (responseBody == null || responseBody.trim().isEmpty()) {
            throw new WeatherSDKException("Empty response from OpenWeatherMap API");
        }
        return switch (statusCode) {
            case 200 -> {
                try {
                    yield objectMapper.readValue(responseBody, responseClass);
                } catch (Exception e) {
                    throw new WeatherSDKException("Failed to parse API response", e);
                }
            }
            case 401 -> throw new InvalidApiKeyException();
            case 404 -> throw new CityNotFoundException(cityName);
            case 429 -> throw new ApiRateLimitException();
            case 500, 502, 503, 504 -> throw new WeatherSDKException("OpenWeatherMap API is temporarily unavailable");
            default -> throw new WeatherSDKException("Unexpected API response: " + statusCode + " - " + responseBody);
        };
    }

    /**
     * Handles HTTP response for list endpoints.
     * Validates status code and maps response to list of specified class.
     */
    private <T> List<T> handleResponseList(HttpResponse<String> response,
                                           String cityName, Class<T> responseClass) throws WeatherSDKException {
        int statusCode = response.statusCode();
        String responseBody = response.body();

        if (responseBody == null || responseBody.trim().isEmpty()) {
            throw new WeatherSDKException("Empty response from OpenWeatherMap API");
        }
        return switch (statusCode) {
            case 200 -> {
                try {
                    JavaType type = objectMapper.getTypeFactory()
                            .constructCollectionType(List.class, responseClass);
                    yield objectMapper.readValue(responseBody, type);

                } catch (Exception e) {
                    throw new WeatherSDKException("Failed to parse API response", e);
                }
            }
            case 401 -> throw new InvalidApiKeyException();
            case 404 -> throw new CityNotFoundException(cityName);
            case 429 -> throw new ApiRateLimitException();
            case 500, 502, 503, 504 -> throw new WeatherSDKException("OpenWeatherMap API is temporarily unavailable");
            default -> throw new WeatherSDKException("Unexpected API response: " + statusCode + " - " + responseBody);
        };
    }
}