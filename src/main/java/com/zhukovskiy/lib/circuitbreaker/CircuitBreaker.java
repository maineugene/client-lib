package com.zhukovskiy.lib.circuitbreaker;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * Circuit Breaker interface for fault tolerance and protecting against external service failures.
 * Implements the Circuit Breaker pattern, which prevents cascading failures
 * in distributed systems by rapidly rejecting requests to unhealthy upstream services.
 * States:
 *   CLOSED - Normal operation; requests are executed normally.
 *   OPEN - Tripped state; requests are rejected immediately.
 *   HALF_OPEN - Recovery check; a limited number of requests are permitted.
 */
public interface CircuitBreaker {

    /**
     * Executes the given operation under the protection of this Circuit Breaker.
     * If the Circuit Breaker is in the CLOSED state, the operation is executed normally.
     * If in the OPEN state, it fails fast and returns an error immediately.
     * If in the HALF_OPEN state, a limited number of requests are permitted to verify recovery.
     *
     * @param operation the task to execute (returns a CompletableFuture)
     * @param <T> the type of the operation result
     * @return a CompletableFuture tracking the operation result or carrying an exception
     */
    <T>CompletableFuture<T> execute(Supplier<CompletableFuture<T>> operation);

    /**
     * Returns the current state of the Circuit Breaker.
     *
     * @return the current state (CLOSED, OPEN, HALF_OPEN)
     */
    CircuitBreakerState getState();

    /**
     * Forces the Circuit Breaker into the OPEN state.
     * All subsequent requests will be short-circuited until {@link #forceClose()} or {@link #reset()} is invoked.
     */
    void forceOpen();

    /**
     * Forces the Circuit Breaker into the CLOSED state.
     * Restores normal operation and resets all metrics and statistics.
     */
    void forceClose();

    /**
     * Resets the Circuit Breaker back to the CLOSED state.
     * Clears all collected statistics and clears any forced states.
     */
    void reset();
}
