package com.greatstep.models.old;

import com.greatstep.models.Sys;
import com.greatstep.models.Weather;
import com.greatstep.models.Wind;
import java.util.List;

/**
 * Data transfer object for OpenWeatherMap API version 2.5 responses.
 * Represents the legacy weather data structure from the older API version.
 * This record maps directly to the JSON structure from API 2.5.
 */
public record WeatherDto25(
        /**
         * List of weather condition descriptions
         */
        List<Weather> weather,

        /**
         * Internal parameter indicating data source
         */
        String base,

        /**
         * Main weather parameters including temperature
         */
        Main main,

        /**
         * Visibility in meters
         */
        Integer visibility,

        /**
         * Wind speed and direction information
         */
        Wind wind,

        /**
         * Cloudiness information
         */
        Clouds clouds,

        /**
         * Time of data calculation, Unix, UTC
         */
        Long dt,

        /**
         * System information including sunrise/sunset times
         */
        Sys sys,

        /**
         * Shift in seconds from UTC
         */
        Integer timezone,

        /**
         * City ID
         */
        Integer id,

        /**
         * City name
         */
        String name,

        /**
         * Internal parameter indicating response status
         */
        Integer cod
) {

    /**
     * Nested record representing main weather parameters.
     * Contains core temperature and atmospheric data.
     */
    public record Main(
            /**
             * Current temperature in configured units
             */
            Double temp,

            /**
             * Human perception of temperature in configured units
             */
            Double feels_like,

            /**
             * Minimum temperature at the moment
             */
            Double temp_min,

            /**
             * Maximum temperature at the moment
             */
            Double temp_max,

            /**
             * Atmospheric pressure in hPa
             */
            Integer pressure,

            /**
             * Humidity percentage
             */
            Integer humidity,

            /**
             * Atmospheric pressure at sea level in hPa
             */
            Integer sea_level,

            /**
             * Atmospheric pressure at ground level in hPa
             */
            Integer grnd_level
    ) {}

    /**
     * Nested record representing cloudiness information.
     */
    public record Clouds(
            /**
             * Cloudiness percentage
             */
            Integer all
    ) {}

}
