package com.example.telefonos.exception;

public class TelefonoNotFoundException extends RuntimeException {
    public TelefonoNotFoundException(String message) {
        super(message);
    }
}
