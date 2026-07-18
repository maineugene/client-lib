/*
package com.zhukovskiy.lib.impl;

import com.zhukovskiy.lib.client.AbstractClient;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import io.github.resilience4j.reactor.circuitbreaker.operator.CircuitBreakerOperator;
import reactor.core.publisher.Mono;

import java.util.function.Supplier;

public class CircuitBreakerManager {

    private final CircuitBreakerRegistry circuitBreakerRegistry;

    public CircuitBreakerManager(CircuitBreakerRegistry circuitBreakerRegistry) {
        this.circuitBreakerRegistry = circuitBreakerRegistry;
    }

    */
/**
     * reactive (WebClient / RSocket)
     *//*

    public <T> Mono<T> decorateMono(AbstractClient client, Mono<T> publisher) {
        CircuitBreaker circuitBreaker = getCircuitBreaker(client);
        return publisher.transformDeferred(CircuitBreakerOperator.of(circuitBreaker));
    }

    */
/**
     * synchronous (RestTemplate / Feign / gRPC / Apache Client)
     *//*

    public <T> T decorateSync(AbstractClient client, Supplier<T> httpCallSupplier) {
        CircuitBreaker circuitBreaker = getCircuitBreaker(client);

        return CircuitBreaker.decorateSupplier(circuitBreaker, httpCallSupplier).get();
    }

    private CircuitBreaker getCircuitBreaker(AbstractClient client) {
        String cbName = client.getClientName() + "-circuit-breaker";
        return circuitBreakerRegistry.circuitBreaker(cbName);
    }
}
*/
