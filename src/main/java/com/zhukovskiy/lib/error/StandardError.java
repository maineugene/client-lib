package com.zhukovskiy.lib.error;

public record StandardError(int httpStatus, String message) {
}
