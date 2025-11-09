package com.greatstep.exception;

/**
 * Thrown when the specified city is not found by the OpenWeatherMap API.
 */
public class CityNotFoundException extends WeatherSDKException {

    /**
     * Constructs a new CityNotFoundException with a detailed message
     * including the city name that was not found.
     *
     * @param cityName the name of the city that could not be found
     */
    public CityNotFoundException(String cityName) {
        super("City not found: " + cityName);
    }
}
