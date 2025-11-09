package com.greatstep.exception;

/**
 * Thrown when the OpenWeatherMap API rate limit is exceeded.
 */
public class ApiRateLimitException extends WeatherSDKException {

    /**
     * Constructs a new ApiRateLimitException with a predefined message indicating rate limit exceeded and suggesting
     * retry later.
     */
    public ApiRateLimitException() {
        super("API rate limit exceeded. Please try again later.");
    }

}
