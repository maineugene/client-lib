package com.zhukovskiy.lib.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.zhukovskiy.lib.circuitbreaker.CircuitBreaker;
import com.zhukovskiy.lib.circuitbreaker.CircuitBreakerConfig;
import com.zhukovskiy.lib.circuitbreaker.CircuitBreakerState;
import com.zhukovskiy.lib.circuitbreaker.DefaultCircuitBreaker;
import com.zhukovskiy.lib.error.ErrorConstant;
import com.zhukovskiy.lib.exception.CircuitBreakerException;
import com.zhukovskiy.lib.exception.ClientException;
import com.zhukovskiy.lib.exception.InternalException;
import org.asynchttpclient.AsyncHttpClient;
import org.asynchttpclient.AsyncHttpClientConfig;
import org.asynchttpclient.Request;
import org.asynchttpclient.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeoutException;
import java.util.function.Supplier;

import static org.asynchttpclient.Dsl.*;

public abstract class AbstractClient implements HttpClient {

    private static final Logger log = LoggerFactory.getLogger(AbstractClient.class);

    private final AsyncHttpClient asyncHttpClient;
    protected final String serviceName;
    protected final CircuitBreaker circuitBreaker;
    protected ObjectMapper objectMapper = new ObjectMapper();

    /**
     * main constructor
     */
    protected AbstractClient(String serviceName, CircuitBreakerConfig circuitBreakerConfig,
                             AsyncHttpClientConfig asyncHttpClientConfig) {
        this.serviceName = serviceName;
        this.circuitBreaker = createCircuitBreaker(circuitBreakerConfig);
        this.asyncHttpClient = asyncHttpClient(asyncHttpClientConfig);
    }

    protected AbstractClient(String serviceName, CircuitBreakerConfig circuitBreakerConfig) {
        this(serviceName, circuitBreakerConfig, defaultAsyncHttpClientConfig());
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
    public <T> CompletableFuture<T> sendGetRequest(Request request, TypeReference<T> typeReference) {
        return executeWithCircuitBreaker(() -> executeRequest(request, typeReference));
    }

    @Override
    public <T> CompletableFuture<T> sendPostRequest(Request request, TypeReference<T> typeReference) {
        return executeWithCircuitBreaker(() -> executeRequest(request, typeReference));
    }

    @Override
    public <T> CompletableFuture<T> sendPutRequest(Request request, TypeReference<T> typeReference) {
        return executeWithCircuitBreaker(() -> executeRequest(request, typeReference));
    }

    @Override
    public <T> CompletableFuture<T> sendPatchRequest(Request request, TypeReference<T> typeReference) {
        return executeWithCircuitBreaker(() -> executeRequest(request, typeReference));
    }

    @Override
    public <T> CompletableFuture<T> sendDeleteRequest(Request request, TypeReference<T> typeReference) {
        return executeWithCircuitBreaker(() -> executeRequest(request, typeReference));
    }

    private <T> CompletableFuture<T> executeWithCircuitBreaker(Supplier<CompletableFuture<T>> operation) {
        if (circuitBreaker.getState() == CircuitBreakerState.OPEN) {
            log.warn("Circuit breaker is open for service: {}", serviceName);
            return CompletableFuture.failedFuture(new CircuitBreakerException(ErrorConstant.CIRCUIT_BREAKER_OPEN));
        }

        return circuitBreaker.execute(operation)
                .exceptionally(throwable -> {
                    //todo
                    Throwable cause = throwable.getCause();

                    throw new InternalException(
                            ErrorConstant.INTERNAL_ERROR,
                            cause != null ? cause.getMessage() : "Unknown error"
                    );
                });
    }

    private <T> CompletableFuture<T> executeRequest(Request request, TypeReference<T> typeReference) {
        return asyncHttpClient.executeRequest(request)
                .toCompletableFuture()
                .thenApply(response -> handleResponse(response, typeReference))
                .exceptionally(throwable -> {
                    Throwable cause = throwable.getCause();

                    if (cause instanceof IOException) {
                        throw new InternalException(ErrorConstant.CONNECTION_ERROR);
                    }
                    if (cause instanceof TimeoutException) {
                        throw new InternalException(ErrorConstant.TIMEOUT_ERROR);
                    }
                    throw new InternalException(ErrorConstant.INTERNAL_ERROR,
                            cause != null ? cause.getMessage() : "Unknown error");
                });
    }

    private <T> T handleResponse(Response response, TypeReference<T> typeReference) {

        int statusCode = response.getStatusCode();
        String responseBody = response.getResponseBody();

        if (statusCode >= 400) {
            handleHttpError(statusCode, responseBody);
        }

        if (statusCode == 204 || responseBody == null || responseBody.isBlank()) {
            return null;
        }

        try {
            return objectMapper.readValue(responseBody, typeReference);
        } catch (Exception e) {
            throw new InternalException(ErrorConstant.INTERNAL_ERROR,
                    "Failed to parse response: " + e.getMessage());
        }
    }

    protected void handleHttpError(int statusCode, String responseBody) {
        switch (statusCode) {
            case 400:
                throw new ClientException(ErrorConstant.BAD_REQUEST, responseBody);
            case 401:
                throw new ClientException(ErrorConstant.UNAUTHORIZED);
            case 403:
                throw new ClientException(ErrorConstant.FORBIDDEN);
            case 404:
                throw new ClientException(ErrorConstant.NOT_FOUND, responseBody);
            case 429:
                throw new ClientException(ErrorConstant.TOO_MANY_REQUESTS, responseBody);
            case 500:
                throw new InternalException(ErrorConstant.INTERNAL_ERROR);
            case 504:
                throw new InternalException(ErrorConstant.SERVICE_UNAVAILABLE, responseBody);
            default:
                if (statusCode >= 400 && statusCode < 500) {
                    throw new ClientException(ErrorConstant.BAD_REQUEST, responseBody);
                } else if (statusCode >= 500) {
                    throw new InternalException(ErrorConstant.INTERNAL_ERROR, responseBody);
                }
        }
    }

    public void close() {
        if (asyncHttpClient != null && !asyncHttpClient.isClosed()) {
            try {
                asyncHttpClient.close();
            } catch (IOException e) {
                log.error("Error closing AsyncHttpClient for service: {}", serviceName, e);
            }
        }
    }
}

