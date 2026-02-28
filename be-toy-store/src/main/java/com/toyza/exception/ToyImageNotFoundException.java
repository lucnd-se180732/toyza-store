package com.toyza.exception;

import org.springframework.http.HttpStatus;

public class ToyImageNotFoundException extends BaseException {
    public ToyImageNotFoundException(Long imageId) {
        super(String.format("Toy image not found with id: %s", imageId), HttpStatus.NOT_FOUND);
    }

    public ToyImageNotFoundException(String toyId, String type) {
        super(String.format("%s not found for toy id: %s", type, toyId), HttpStatus.NOT_FOUND);
    }

    public static ToyImageNotFoundException primaryImageNotFound(String toyId) {
        return new ToyImageNotFoundException(toyId, "Primary image");
    }
}
