package com.zhukovskiy.lib.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.zhukovskiy.lib.circuitbreaker.CircuitBreaker;
import com.zhukovskiy.lib.circuitbreaker.CircuitBreakerConfig;
import com.zhukovskiy.lib.circuitbreaker.CircuitBreakerState;
import com.zhukovskiy.lib.circuitbreaker.DefaultCircuitBreaker;
import com.zhukovskiy.lib.error.ErrorConstant;
import com.zhukovskiy.lib.exception.CircuitBreakerException;
import org.asynchttpclient.AsyncHttpClient;
import org.asynchttpclient.AsyncHttpClientConfig;
import org.asynchttpclient.Request;
import org.asynchttpclient.RequestBuilder;
import org.asynchttpclient.Response;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

import static org.asynchttpclient.Dsl.*;

public abstract class AbstractClient implements HttpClient {

    private final AsyncHttpClient asyncHttpClient;
    protected final String serviceName;
    protected final CircuitBreaker circuitBreaker;
    protected ObjectMapper objectMapper = new ObjectMapper();

    protected AbstractClient(String serviceName, CircuitBreakerConfig circuitBreakerConfig) {
        this(serviceName, circuitBreakerConfig, defaultAsyncHttpClientConfig());
    }

    /**
     * main constructor
     */
    protected AbstractClient(String serviceName, CircuitBreakerConfig circuitBreakerConfig,
                             AsyncHttpClientConfig asyncHttpClientConfig) {
        this.serviceName = serviceName;
        this.circuitBreaker = createCircuitBreaker(circuitBreakerConfig);
        this.asyncHttpClient = asyncHttpClient(asyncHttpClientConfig);
    }

    private CircuitBreaker createCircuitBreaker(CircuitBreakerConfig circuitBreakerConfig) {
        return new DefaultCircuitBreaker(circuitBreakerConfig, serviceName);
    }

    private static AsyncHttpClientConfig defaultAsyncHttpClientConfig() {
        return config()
                .setConnectTimeout(Duration.ofSeconds(5))
                .setRequestTimeout(Duration.ofSeconds(20))
                .setMaxConnections(500)
                .setMaxConnectionsPerHost(100)
                .setFollowRedirect(true)
                .setCompressionEnforced(true)
                .build();
    }

    @Override
    public <T> CompletableFuture<T> sendGet(Request request, TypeReference<T> typeReference) {
        return executeWithCircuitBreaker(() -> executeRequest(request, typeReference));
    }

    @Override
    public <T> CompletableFuture<T> sendPost(Request request, TypeReference<T> typeReference) {
        return executeWithCircuitBreaker(() -> executeRequest(request, typeReference));
    }

    @Override
    public <T> CompletableFuture<T> sendPut(Request request, TypeReference<T> typeReference) {
        return executeWithCircuitBreaker(() -> executeRequest(request, typeReference));
    }

    @Override
    public <T> CompletableFuture<T> sendPatch(Request request, TypeReference<T> typeReference) {
        return executeWithCircuitBreaker(() -> executeRequest(request, typeReference));
    }

    @Override
    public <T> CompletableFuture<T> sendDelete(Request request, TypeReference<T> typeReference) {
        return executeWithCircuitBreaker(() -> executeRequest(request, typeReference));
    }

    private <T> CompletableFuture<T> executeWithCircuitBreaker(Supplier<CompletableFuture<T>> operation) {
        if (circuitBreaker.getState() == CircuitBreakerState.OPEN) {
            return CompletableFuture.failedFuture(new CircuitBreakerException(ErrorConstant.CIRCUIT_BREAKER_OPEN))
        }

        return circuitBreaker.execute(operation);
    }

    private <T> CompletableFuture<T> executeRequest(Request request, TypeReference<T> typeReference) {
        return asyncHttpClient.executeRequest(request)
                .toCompletableFuture()
                .thenApply(response -> handleResponse(response, typeReference))
    }

    private <T> T handleResponse(Response response, TypeReference<T> typeReference) {

        try {
            return objectMapper.readValue(responseBody, typeReference);
        } catch (Exception e) {
            throw new ServiceException(ErrorConstants.INTERNAL_ERROR,
                    "Failed to parse response: " + e.getMessage());
        }
    }

    protected void handleHttpError(int statusCode, String responseBody) {
        switch (statusCode) {
        }
    }
}

