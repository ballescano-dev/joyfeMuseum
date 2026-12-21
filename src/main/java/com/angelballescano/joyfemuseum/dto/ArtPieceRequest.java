package com.angelballescano.joyfemuseum.dto;

import com.angelballescano.joyfemuseum.model.ArtPeriod;
import com.angelballescano.joyfemuseum.model.PieceType;

public record ArtPieceRequest(String museumId, String name, String author, int year, boolean isRestored, ArtPeriod period, PieceType type) { }
