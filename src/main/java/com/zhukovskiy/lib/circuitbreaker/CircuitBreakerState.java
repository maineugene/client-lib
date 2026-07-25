package com.zhukovskiy.lib.circuitbreaker;

public enum CircuitBreakerState {

    /**
     * Closed state -- normal operation
     * All requests are allowed to pass through, and failure statistics are being tracked.
     */
    CLOSED,

    /**
     * Open state -- protection is activated
     * All requests are rejected immediately without being executed.
     * Transitions to HALF_OPEN after the sleepWindow expires.
     */
    OPEN,

    /**
     * Half-open state -- recovery check
     * A limited number of trial requests are permitted to test the system.
     * Success transitions to CLOSED, while any failure trips back to OPEN.
     */
    HALF_OPEN
}
