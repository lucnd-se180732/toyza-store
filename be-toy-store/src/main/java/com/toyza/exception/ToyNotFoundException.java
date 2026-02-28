package com.toyza.exception;

import org.springframework.http.HttpStatus;

public class ToyNotFoundException extends BaseException {
    public ToyNotFoundException(String toyId) {
        super(String.format("Toy not found with id: %s", toyId), HttpStatus.NOT_FOUND);
    }

    public static ToyNotFoundException withMessage(String message) {
        return new ToyNotFoundException(message);
    }
}
