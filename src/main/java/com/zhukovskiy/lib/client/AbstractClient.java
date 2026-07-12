/*
package com.zhukovskiy.lib.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.zhukovskiy.lib.circuitbreaker.CircuitBreaker;
import com.zhukovskiy.lib.circuitbreaker.CircuitBreakerConfig;
import com.zhukovskiy.lib.circuitbreaker.CircuitBreakerState;
import com.zhukovskiy.lib.circuitbreaker.DefaultCircuitBreaker;
import com.zhukovskiy.lib.error.ErrorConstant;
import com.zhukovskiy.lib.exception.CircuitBreakerException;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public abstract class AbstractClient implements HttpClient {

    protected final String serviceName;
    protected final CircuitBreaker circuitBreaker;

    public AbstractClient(String serviceName, CircuitBreaker circuitBreaker) {
        this.serviceName = serviceName;
        this.circuitBreaker = circuitBreaker;
    }

    public AbstractClient(String serviceName, CircuitBreakerConfig circuitBreakerConfig) {
        this.serviceName = serviceName;
        this.circuitBreaker = createCircuitBreaker(circuitBreakerConfig);
    }

    private CircuitBreaker createCircuitBreaker(CircuitBreakerConfig circuitBreakerConfig) {
        return new DefaultCircuitBreaker(circuitBreakerConfig, serviceName);
    }

    @Override
    public <T> CompletableFuture<T> sendGetRequest(RequestBuilder requestBuilder, String path,
                                                   TypeReference<T> typeReference) {
        return executeWithCircuitBreaker(() -> );
    }

    @Override
    public <T> CompletableFuture<T> sendPostRequest(RequestBuilder requestBuilder,
                                                    String path,
                                                    Object requestBody,
                                                    TypeReference<T> typeReference) {
        return executeWithCircuitBreaker(() -> );
    }

    @Override
    public <T> CompletableFuture<T> sendPutRequest(RequestBuilder requestBuilder,
                                                   String path,
                                                   Object requestBody,
                                                   TypeReference<T> typeReference) {
        return executeWithCircuitBreaker(() -> );
    }

    @Override
    public <T> CompletableFuture<T> sendPatchRequest(RequestBuilder requestBuilder,
                                                     String path,
                                                     Object requestBody,
                                                     TypeReference<T> typeReference) {
        return executeWithCircuitBreaker(() -> );
    }

    @Override
    public <T> CompletableFuture<T> sendDeleteRequest(RequestBuilder requestBuilder,
                                                      String path,
                                                      TypeReference<T> typeReference) {
        return executeWithCircuitBreaker(() -> );
    }

    private <T> CompletableFuture<T> executeWithCircuitBreaker(Supplier<CompletableFuture<T>> operation) {
        if (circuitBreaker.getState() == CircuitBreakerState.OPEN) {
            return CompletableFuture.failedFuture(new CircuitBreakerException(ErrorConstant.CIRCUIT_BREAKER_OPEN))
        }

        return circuitBreaker.execute(operation);
    }

    protected abstract <T> CompletableFuture<T> doSendGetRequest()

    protected void handleHttpError(int statusCode, String responseBody) {
        switch (statusCode) {
        }
    }
}
*/
