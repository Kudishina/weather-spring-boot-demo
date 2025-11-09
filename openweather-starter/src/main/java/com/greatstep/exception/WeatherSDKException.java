package com.greatstep.exception;

/**
 * Base exception class for all Weather SDK related errors.
 */
public class WeatherSDKException extends RuntimeException {

    /**
     * Constructs a new WeatherSDKException with the specified detail message.
     * The message should provide meaningful information about the error context.
     *
     * @param message the detailed error message describing the exception
     */
    public WeatherSDKException(String message) {
        super(message);
    }

    /**
     * Constructs a new WeatherSDKException with the specified detail message and cause.
     * This constructor is useful for wrapping lower-level exceptions while providing
     * SDK-specific context.
     *
     * @param message the detailed error message describing the exception
     * @param cause the underlying cause of this exception (e.g., IOException, JSON parsing error)
     */
    public WeatherSDKException(String message, Throwable cause) {
        super(message, cause);
    }

}
