package com.greatstep.mapper;

import com.greatstep.models.Sys;
import com.greatstep.models.Weather;
import com.greatstep.models.WeatherDTO;
import com.greatstep.models.WeatherDTO.Temperature;
import com.greatstep.models.Wind;
import com.greatstep.models.actual.WeatherDto30;
import com.greatstep.models.old.WeatherDto25;

/**
 * Mapper class for converting between different weather data DTOs.
 * Provides static methods to transform API-specific data structures
 * into the SDK's standardized WeatherDTO format.
 */
public class WeatherMapper {

    /**
     * Converts WeatherDto25 (legacy API version 2.5) to standardized WeatherDTO.
     *
     * @param weatherDto25 the legacy API response object
     * @return standardized WeatherDTO with all relevant weather data
     */
    public static WeatherDTO toWeatherDTO(WeatherDto25 weatherDto25) {
        return new WeatherDTO(
                getWeather(weatherDto25),
                new Temperature(getTemp(weatherDto25), getFeelsLike(weatherDto25)),
                weatherDto25.visibility(),
                weatherDto25.wind(),
                weatherDto25.dt(),
                weatherDto25.sys(),
                weatherDto25.timezone(),
                weatherDto25.name()
        );
    }

    /**
     * Converts WeatherDto30 (current API version 3.0) to standardized WeatherDTO.
     *
     * @param weatherDto30 the current API response object
     * @param city the city name for the weather data
     * @return standardized WeatherDTO with all relevant weather data
     */
    public static WeatherDTO toWeatherDTO(WeatherDto30 weatherDto30, String city) {
        return new WeatherDTO(
                getWeather(weatherDto30),
                new Temperature(getTemp(weatherDto30), getFeelsLike(weatherDto30)),
                weatherDto30.current() != null ? weatherDto30.current().visibility() : null,
                getWind(weatherDto30),
                weatherDto30.current() != null ? weatherDto30.current().dt() : null,
                getSys(weatherDto30),
                weatherDto30.timezone_offset(),
                city
        );
    }

    /**
     * Extracts wind data from WeatherDto30 object.
     *
     * @param weatherDto30 the API response object
     * @return Wind object containing wind speed, or null if data is unavailable
     */
    private static Wind getWind(WeatherDto30 weatherDto30) {
        if(weatherDto30.current() != null) {
            return new Wind(weatherDto30.current().wind_speed());
        }
        return null;
    }

    /**
     * Extracts system data (sunrise/sunset times) from WeatherDto30 object.
     *
     * @param weatherDto30 the API response object
     * @return Sys object containing sunrise and sunset times, or null if data is unavailable
     */
    private static Sys getSys(WeatherDto30 weatherDto30) {
        if(weatherDto30.current() != null) {
            return new Sys(weatherDto30.current().sunrise(), weatherDto30.current().sunset());
        }
        return null;
    }

    /**
     * Extracts weather description from WeatherDto25 object.
     *
     * @param weatherDto25 the legacy API response object
     * @return Weather object containing main description, or null if data is unavailable
     */
    private static Weather getWeather(WeatherDto25 weatherDto25) {
        if(weatherDto25 != null && weatherDto25.weather() != null && !weatherDto25.weather().isEmpty()) {
            return weatherDto25.weather().getFirst();
        }
        return null;
    }

    /**
     * Extracts weather description from WeatherDto30 object.
     *
     * @param weatherDto30 the current API response object
     * @return Weather object containing main description, or null if data is unavailable
     */
    private static Weather getWeather(WeatherDto30 weatherDto30) {
        if(weatherDto30 != null && weatherDto30.current() != null
                && weatherDto30.current().weather() != null
                && !weatherDto30.current().weather().isEmpty()) {
            return weatherDto30.current().weather().getFirst();
        }
        return null;
    }

    /**
     * Extracts temperature from WeatherDto30 object.
     *
     * @param weatherDto30 the current API response object
     * @return temperature value in configured units, or null if data is unavailable
     */
    private static Double getTemp(WeatherDto30 weatherDto30) {
        if(weatherDto30 != null && weatherDto30.current() != null){
            return weatherDto30.current().temp();
        }
        return null;
    }

    /**
     * Extracts temperature from WeatherDto25 object.
     *
     * @param weatherDto25 the legacy API response object
     * @return temperature value in configured units, or null if data is unavailable
     */
    private static Double getTemp(WeatherDto25 weatherDto25) {
        if(weatherDto25 != null && weatherDto25.main() != null){
            return weatherDto25.main().temp();
        }
        return null;
    }

    /**
     * Extracts "feels like" temperature from WeatherDto25 object.
     *
     * @param weatherDto25 the legacy API response object
     * @return "feels like" temperature value, or null if data is unavailable
     */
    private static Double getFeelsLike(WeatherDto25 weatherDto25) {
        if(weatherDto25 != null && weatherDto25.main() != null){
            return weatherDto25.main().feels_like();
        }
        return null;
    }

    /**
     * Extracts "feels like" temperature from WeatherDto30 object.
     *
     * @param weatherDto30 the current API response object
     * @return "feels like" temperature value, or null if data is unavailable
     */
    private static Double getFeelsLike(WeatherDto30 weatherDto30) {
        if(weatherDto30 != null && weatherDto30.current() != null){
            return weatherDto30.current().feels_like();
        }
        return null;
    }
}
