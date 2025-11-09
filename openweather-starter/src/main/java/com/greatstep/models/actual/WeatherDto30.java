package com.greatstep.models.actual;

import com.greatstep.models.Weather;
import java.util.List;

/**
 * Data transfer object for OpenWeatherMap API version 3.0 responses.
 * Represents the complete weather data structure returned by the current API.
 * This record maps directly to the JSON structure from the One Call API 3.0.
 */
public record WeatherDto30(
        /**
         * Latitude of the location
         */
        Double lat,

        /**
         * Longitude of the location
         */
        Double lon,

        /**
         * Timezone name for the location (e.g., "America/New_York")
         */
        String timezone,

        /**
         * Shift in seconds from UTC
         */
        Integer timezone_offset,

        /**
         * Current weather data for the location
         */
        Current current
) {

    /**
     * Nested record representing current weather conditions.
     * Contains detailed meteorological data for the current moment.
     */
    public record Current(
            /**
             * Current time, Unix, UTC
             */
            Long dt,

            /**
             * Sunrise time, Unix, UTC
             */
            Long sunrise,

            /**
             * Sunset time, Unix, UTC
             */
            Long sunset,

            /**
             * Temperature in configured units
             */
            Double temp,

            /**
             * Human perception of weather in configured units
             */
            Double feels_like,

            /**
             * Atmospheric pressure in hPa
             */
            Integer pressure,

            /**
             * Humidity percentage
             */
            Integer humidity,

            /**
             * Dew point temperature in configured units
             */
            Double dew_point,

            /**
             * UV index
             */
            Double uvi,

            /**
             * Cloudiness percentage
             */
            Integer clouds,

            /**
             * Visibility in meters
             */
            Integer visibility,

            /**
             * Wind speed in configured units
             */
            Double wind_speed,

            /**
             * Wind direction in degrees
             */
            Integer wind_deg,

            /**
             * Wind gust speed in configured units
             */
            Double wind_gust,

            /**
             * List of weather condition descriptions
             */
            List<Weather> weather
    ) {
    }
}