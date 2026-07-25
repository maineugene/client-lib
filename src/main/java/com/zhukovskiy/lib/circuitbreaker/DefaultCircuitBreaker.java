package com.zhukovskiy.lib.circuitbreaker;

import com.zhukovskiy.lib.error.ErrorConstant;
import com.zhukovskiy.lib.exception.CircuitBreakerException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

public class DefaultCircuitBreaker implements CircuitBreaker {

    private static final Logger log = LoggerFactory.getLogger(DefaultCircuitBreaker.class);

    private final CircuitBreakerConfig circuitBreakerConfig;
    private final String serviceName;

    private volatile CircuitBreakerState circuitBreakerState = CircuitBreakerState.CLOSED;
    private volatile boolean forcedOpen = false;
    private volatile boolean forcedClose = false;

    private volatile Instant lastFailureTime;
    private final AtomicInteger failureRequestCount = new AtomicInteger(0);
    private final AtomicInteger successRequestCount = new AtomicInteger(0);
    private final AtomicInteger halfOpenRequestCount = new AtomicInteger(0);
    private final AtomicInteger totalRequestCount = new AtomicInteger(0);

    public DefaultCircuitBreaker(String serviceName, CircuitBreakerConfig circuitBreakerConfig) {
        this.circuitBreakerConfig = circuitBreakerConfig;
        this.serviceName = serviceName;
        this.lastFailureTime = Instant.now();

        log.info("Circuit breaker created for service: {}, with config: {}", serviceName, circuitBreakerConfig);
    }

    @Override
    public <T> CompletableFuture<T> execute(Supplier<CompletableFuture<T>> operation) {
        if (forcedOpen) {
            log.warn("Circuit Breaker forced OPEN for service: {}", serviceName);            return CompletableFuture.failedFuture(
                    new CircuitBreakerException(ErrorConstant.CIRCUIT_BREAKER_OPEN));
        }

        if (forcedClose) {
            log.debug("Circuit Breaker forced CLOSED for service: {}", serviceName);
            return executeOperation(operation);
        }

        if (circuitBreakerState == CircuitBreakerState.OPEN) {
            if (shouldTransitionToHalfOpen()) {

            }
        }

        if (circuitBreakerState == CircuitBreakerState.HALF_OPEN) {

        }

        return executeOperation(operation);
    }

    private boolean shouldTransitionToHalfOpen() {
        if (circuitBreakerState != CircuitBreakerState.OPEN) {
            return false;
        }

        long elapsedTime = Duration.between(lastFailureTime, Instant.now()).toMillis();
        boolean shouldTransition = elapsedTime >= circuitBreakerConfig.getSleepWindowMillis();

        return shouldTransition;
    }

    public <T> CompletableFuture<T> executeOperation(Supplier<CompletableFuture<T>> operation) {
        totalRequestCount.incrementAndGet();

        return null;
    }

    @Override
    public CircuitBreakerState getState() {
        return circuitBreakerState;
    }

    @Override
    public void forceOpen() {
        forcedOpen = true;
        forcedClose = false;
        transitionTo(CircuitBreakerState.OPEN);
        lastFailureTime = Instant.now();
        resetCounters();
        log.info("Circuit breaker for {} forced OPEN", serviceName);
    }

    @Override
    public void forceClose() {
        forcedClose = true;
        forcedOpen = false;
        transitionTo(CircuitBreakerState.CLOSED);
        resetCounters();
        log.info("Circuit breaker for {} forced CLOSED", serviceName);
    }

    @Override
    public void reset() {
        forcedOpen = false;
        forcedClose = false;
        transitionTo(CircuitBreakerState.CLOSED);
        resetCounters();
        log.info("Circuit breaker for {} reset to closed", serviceName);
    }

    private void resetCounters() {
        failureRequestCount.set(0);
        successRequestCount.set(0);
        totalRequestCount.set(0);
        halfOpenRequestCount.set(0);
    }

    private void transitionTo(CircuitBreakerState newState) {
        circuitBreakerState = newState;
        log.info("Circuit breaker for {} changed state to {}", serviceName, newState);
    }
}
