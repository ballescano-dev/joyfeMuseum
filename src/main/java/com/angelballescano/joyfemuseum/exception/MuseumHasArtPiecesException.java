package com.angelballescano.joyfemuseum.exception;

public class MuseumHasArtPiecesException extends ArtException {
    public MuseumHasArtPiecesException(String museumId) {
        super("El museo con id " + museumId + " tiene piezas de arte en su interior.");
    }
}
