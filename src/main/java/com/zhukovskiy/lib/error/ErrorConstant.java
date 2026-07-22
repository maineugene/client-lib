package com.zhukovskiy.lib.error;

public final class ErrorConstant {

    public static final StandardError INTERNAL_ERROR =
            new StandardError(500, "Internal server error");

    public static final StandardError SERVICE_UNAVAILABLE =
            new StandardError(503, "Service temporarily unavailable");

    public static final StandardError TIMEOUT_ERROR =
            new StandardError(504, "Response timeout exceeded");

    public static final StandardError CONNECTION_ERROR =
            new StandardError(500, "Connection error");

    public static final StandardError UNKNOWN_ERROR =
            new StandardError(500, "Unknown error");

    // Client errors
    public static final StandardError BAD_REQUEST =
            new StandardError(400, "Bad request");

    public static final StandardError UNAUTHORIZED =
            new StandardError(401, "Unauthorized");

    public static final StandardError FORBIDDEN =
            new StandardError(403, "Forbidden");

    public static final StandardError NOT_FOUND =
            new StandardError(404, "Resource not found");

    public static final StandardError VALIDATION_ERROR =
            new StandardError(400, "Data validation error");

    public static final StandardError TOO_MANY_REQUESTS =
            new StandardError(429, "Too many requests");

    /**
     * Circuit Breaker errors
     */
    public static final StandardError CIRCUIT_BREAKER_OPEN =
            new StandardError(503, "Circuit breaker is open. Service unavailable");

    public static final StandardError CIRCUIT_BREAKER_TIMEOUT =
            new StandardError(504, "Circuit breaker timeout exceeded");

    private ErrorConstant() {}
}
