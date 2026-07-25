package com.zhukovskiy.lib.circuitbreaker;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class CircuitBreakerConfig {

    /**
     * The number of failures required to trip the circuit breaker to the OPEN state.
     */
    @Builder.Default
    private final int failureThreshold = 3;

    /**
     * The number of consecutive successful requests required to transition from HALF_OPEN back to CLOSED.
     */
    @Builder.Default
    private final int successThreshold = 2;

    /**
     * The maximum execution time in milliseconds allowed for an operation before it times out.
     */
    @Builder.Default
    private final long timeoutMillis = 3000;

    /**
     * The duration in milliseconds to wait in the OPEN state before attempting to transition to HALF_OPEN.
     */
    @Builder.Default
    private final long sleepWindowMillis = 15000;

    /**
     * The size of the sliding window used to track metrics and statistics.
     */
    @Builder.Default
    private final int slidingWindowSize = 20;

    @Override
    public String toString() {
        return "CircuitBreakerConfig{" +
                "failureThreshold=" + failureThreshold +
                ", successThreshold=" + successThreshold +
                ", timeoutMillis=" + timeoutMillis +
                ", sleepWindowMillis=" + sleepWindowMillis +
                ", slidingWindowSize=" + slidingWindowSize +
                '}';
    }
}
