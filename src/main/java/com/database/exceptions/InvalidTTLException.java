package com.database.exceptions;

public class InvalidTTLException extends Exception {
    public InvalidTTLException(String message) {
        super(message);
    }
}