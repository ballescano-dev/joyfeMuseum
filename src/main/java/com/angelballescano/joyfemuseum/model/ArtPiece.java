package com.angelballescano.joyfemuseum.model;

public record ArtPiece(String id, String museumId, String name, String author, int year, boolean isRestored, ArtPeriod period, PieceType type) { }
