package com.zhukovskiy.lib.circuitbreaker;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class DefaultCircuitBreaker implements CircuitBreaker {

    private CircuitBreakerConfig cbConfig;
    private String serviceName;

    public DefaultCircuitBreaker(CircuitBreakerConfig cbConfig, String serviceName) {
        this.cbConfig = cbConfig;
        this.serviceName = serviceName;
    }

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
