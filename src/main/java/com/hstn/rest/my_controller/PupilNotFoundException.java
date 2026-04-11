package com.hstn.rest.my_controller;

public class PupilNotFoundException extends RuntimeException{

    public PupilNotFoundException() {
    }

    public PupilNotFoundException(String message) {
        super(message);
    }

    public PupilNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
