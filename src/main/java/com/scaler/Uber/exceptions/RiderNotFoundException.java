package com.scaler.Uber.exceptions;

public class RiderNotFoundException extends RuntimeException{
    public RiderNotFoundException() {
    }

    public RiderNotFoundException(String message) {
        super(message);
    }
}
