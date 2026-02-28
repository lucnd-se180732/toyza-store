package com.toyza.exception;

import org.springframework.http.HttpStatus;

public class ToyImageBadRequestException extends BaseException {
    public ToyImageBadRequestException(String message) {
        super(message, HttpStatus.BAD_REQUEST);
    }

    public static ToyImageBadRequestException invalidImageUrl() {
        return new ToyImageBadRequestException("Image URL cannot be empty");
    }

    public static ToyImageBadRequestException invalidToyId(String toyId) {
        return new ToyImageBadRequestException(String.format("Invalid toy id format: %s", toyId));
    }
}
