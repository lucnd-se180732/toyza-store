package com.toyza.exception;

import org.springframework.http.HttpStatus;

public class ToyImageConflictException extends BaseException {
    public ToyImageConflictException(String toyId) {
        super(String.format("Primary image already exists for toy id: %s. Cannot have multiple primary images.", toyId), HttpStatus.CONFLICT);
    }

    public static ToyImageConflictException primaryImageAlreadyExists(String toyId) {
        return new ToyImageConflictException(toyId);
    }
}
