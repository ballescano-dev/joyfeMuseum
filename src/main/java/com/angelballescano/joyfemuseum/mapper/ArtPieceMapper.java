package com.angelballescano.joyfemuseum.mapper;

import com.angelballescano.joyfemuseum.dto.ArtPieceRequest;
import com.angelballescano.joyfemuseum.dto.ArtPieceResponse;
import com.angelballescano.joyfemuseum.dto.ArtPieceSummaryResponse;
import com.angelballescano.joyfemuseum.model.ArtPiece;
import org.springframework.stereotype.Component;

@Component
public class ArtPieceMapper {
    public ArtPiece toEntity(String id, ArtPieceRequest request) {
        return new ArtPiece(
            id,
            request.museumId(),
            request.name(),
            request.author(),
            request.year(),
            request.isRestored(),
            request.period(),
            request.type()
        );
    }

    public ArtPieceResponse toResponse(ArtPiece artPiece) {
        return new ArtPieceResponse(
            artPiece.id(),
            artPiece.museumId(),
            artPiece.name(),
            artPiece.author(),
            artPiece.year(),
            artPiece.isRestored(),
            artPiece.period(),
            artPiece.type()
        );
    }

    public ArtPieceSummaryResponse toSummary(ArtPiece artPiece) {
        return new ArtPieceSummaryResponse(artPiece.id(), artPiece.name());
    }
}
