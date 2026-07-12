package com.zhukovskiy.lib.circuitbreaker;

import lombok.Builder;

@Builder
public class CircuitBreakerConfig {

    @Builder.Default
    private final int failureThreshold = 3;

    @Builder.Default
    private final int successThreshold = 2; //amount of success requests for closing

    @Builder.Default
    private final int timeoutMillis = 5000;
}
