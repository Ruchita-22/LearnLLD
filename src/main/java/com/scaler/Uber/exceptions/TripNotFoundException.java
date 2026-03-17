package com.scaler.Uber.exceptions;

public class TripNotFoundException extends RuntimeException{
    public TripNotFoundException() {
    }

    public TripNotFoundException(String message) {
        super(message);
    }
}
