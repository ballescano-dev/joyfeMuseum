package com.angelballescano.joyfemuseum.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class ArtPieceAlreadyExistsException extends RuntimeException {
    public ArtPieceAlreadyExistsException(String artPieceId) {
        super("Ya existe una pieza de arte con el id " + artPieceId);
    }
}
