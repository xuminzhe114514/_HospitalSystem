package com.example.hospitalsystem.exception;

public class MultipleUserException extends RuntimeException {
    public MultipleUserException(String message) {
        super(message);
    }
}
