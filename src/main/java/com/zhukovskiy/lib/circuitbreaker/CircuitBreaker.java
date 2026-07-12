package com.zhukovskiy.lib.circuitbreaker;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public interface CircuitBreaker {

    /**
     * executes operation with CB defence
     */
    <T>CompletableFuture<T> execute(Supplier<CompletableFuture<T>> operation);

    CircuitBreakerState getState();

    void forceOpen();

    void forceClose();
}
