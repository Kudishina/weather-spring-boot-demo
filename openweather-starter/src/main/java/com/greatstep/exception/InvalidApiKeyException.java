package com.greatstep.exception;

/**
 * Thrown when an invalid API key is provided or the API key is rejected by OpenWeatherMap.
 */
public class InvalidApiKeyException extends WeatherSDKException {

    /**
     * Constructs a new InvalidApiKeyException with a predefined message
     * indicating that the provided API key is invalid.
     */
    public InvalidApiKeyException() {
        super("Invalid API key provided");
    }
}
