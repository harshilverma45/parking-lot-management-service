package com.parkinglot.exception;

public class InvalidGateException extends RuntimeException {
    public InvalidGateException(String message) {
        super(message);
    }
}
