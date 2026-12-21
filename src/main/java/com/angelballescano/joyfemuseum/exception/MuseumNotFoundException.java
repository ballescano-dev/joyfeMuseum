package com.angelballescano.joyfemuseum.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class MuseumNotFoundException extends ArtException {
    public MuseumNotFoundException(String museumId) {
        super("No existe ningún museo con el id " + museumId);
    }
}
