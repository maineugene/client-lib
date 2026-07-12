package com.zhukovskiy.lib.exception;

import com.zhukovskiy.lib.error.StandardError;

public class CircuitBreakerException extends RuntimeException {

    public CircuitBreakerException(String message) {
        super(message);
    }

    public CircuitBreakerException(StandardError error) {
        super(error.message());
    }
}
