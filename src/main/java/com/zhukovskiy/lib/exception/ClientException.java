package com.zhukovskiy.lib.exception;

import com.zhukovskiy.lib.error.StandardError;

public class ClientException extends RuntimeException {

    public ClientException(String message) {
        super(message);
    }

    public ClientException(StandardError error) {
        super(error.message());
    }

    public ClientException(StandardError error, String specificMessage) {
        super(error.message() + specificMessage);
    }
}
