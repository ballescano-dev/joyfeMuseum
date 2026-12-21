package com.angelballescano.joyfemuseum.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ArtPieceNotFoundException extends RuntimeException {
    public ArtPieceNotFoundException(String artPieceId) {
        super("No existe ninguna pieza de arte con el id " + artPieceId);
    }
}
