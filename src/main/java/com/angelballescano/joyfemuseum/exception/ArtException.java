package com.angelballescano.joyfemuseum.exception;

public abstract class ArtException extends RuntimeException {
    protected ArtException(String message) {
        super(message);
    }
}
