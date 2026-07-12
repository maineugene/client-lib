package com.zhukovskiy.lib.circuitbreaker;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class DefaultCircuitBreaker implements CircuitBreaker {


    @Override
    public <T> CompletableFuture<T> execute(Supplier<CompletableFuture<T>> operation) {
        return null;
    }

    @Override
    public CircuitBreakerState getState() {
        return null;
    }

    @Override
    public void forceOpen() {

    }

    @Override
    public void forceClose() {

    }
}
