package com.angelballescano.joyfemuseum.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class MuseumAlreadyExistsException extends ArtException {
    public MuseumAlreadyExistsException(String museumId) {
        super("Ya existe un museo con id " + museumId);
    }
}
