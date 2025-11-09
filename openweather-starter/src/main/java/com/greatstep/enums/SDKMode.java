package com.greatstep.enums;

public enum SDKMode {
    /**
     * On-demand mode: Weather information is updated only when explicitly requested by the customer.
     */
    ON_DEMAND,

    /**
     * Polling mode: SDK automatically requests new weather information for all stored locations to provide zero-latency
     * response for customer requests.
     */
    POLLING
}
