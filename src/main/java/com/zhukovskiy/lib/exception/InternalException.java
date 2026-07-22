package com.zhukovskiy.lib.exception;

import com.zhukovskiy.lib.error.StandardError;

public class InternalException extends RuntimeException {

    public InternalException(String message) {
        super(message);
    }

    public InternalException(StandardError error) {
        super(error.message());
    }

    public InternalException(StandardError error, String specificMessage) {
        super(error.message() + specificMessage);
    }
}
