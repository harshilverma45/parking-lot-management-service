package com.parkinglot.exception;

import java.time.LocalDateTime;

public class ApiError {

    private final LocalDateTime timestamp;
    private final int status;
    private final String error;
    private final ErrorCode errorCode;
    private final String message;
    private final String path;

    public ApiError(int status, String error, ErrorCode errorCode, String message, String path) {
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.error = error;
        this.errorCode = errorCode;
        this.message = message;
        this.path = path;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    public int getStatus() {
        return status;
    }
    public String getError() {
        return error;
    }
    public ErrorCode getErrorCode() {
        return errorCode;
    }
    public String getMessage() {
        return message;
    }
    public String getPath() {
        return path;
    }
}

