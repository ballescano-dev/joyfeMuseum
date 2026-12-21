package com.angelballescano.joyfemuseum.repository;

import com.angelballescano.joyfemuseum.model.ArtPiece;

import java.util.List;

public interface ArtPieceRepository extends Repository<ArtPiece, String> {
    List<ArtPiece> findByMuseumId(String id);
    List<ArtPiece> findByYear(int year);
}
