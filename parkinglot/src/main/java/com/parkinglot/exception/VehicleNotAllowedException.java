package com.parkinglot.exception;

public class VehicleNotAllowedException extends RuntimeException {
    public VehicleNotAllowedException(String message) {
        super(message);
    }
}
