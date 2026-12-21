package com.angelballescano.joyfemuseum.service;

import com.angelballescano.joyfemuseum.dto.ArtPieceRequest;
import com.angelballescano.joyfemuseum.dto.ArtPieceResponse;
import com.angelballescano.joyfemuseum.dto.ArtPieceSummaryResponse;
import com.angelballescano.joyfemuseum.exception.ArtPieceNotFoundException;
import com.angelballescano.joyfemuseum.exception.MuseumNotFoundException;
import com.angelballescano.joyfemuseum.mapper.ArtPieceMapper;
import com.angelballescano.joyfemuseum.model.ArtPeriod;
import com.angelballescano.joyfemuseum.model.ArtPiece;
import com.angelballescano.joyfemuseum.model.Museum;
import com.angelballescano.joyfemuseum.model.PieceType;
import com.angelballescano.joyfemuseum.repository.ArtPieceRepository;
import com.angelballescano.joyfemuseum.repository.MuseumRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class ArtPieceService {
    private final ArtPieceRepository artPieceRepository;
    private final ArtPieceMapper artPieceMapper;
    private final MuseumRepository museumRepository;
    private final MuseumService museumService;

    public ArtPieceService(
        ArtPieceRepository artPieceRepository,
        ArtPieceMapper artPieceMapper,
        MuseumRepository museumRepository,
        MuseumService museumService
    ) {
        this.artPieceRepository = artPieceRepository;
        this.artPieceMapper = artPieceMapper;
        this.museumRepository = museumRepository;
        this.museumService = museumService;
    }

    public List<ArtPieceSummaryResponse> findAll(ArtPeriod period, PieceType type, Integer year) {
        return artPieceRepository.findAll().stream()
            .filter(artPiece -> period == null || artPiece.period() == period)
            .filter(artPiece -> type == null || artPiece.type() == type)
            .filter(artPiece -> year == null || artPiece.year() == year)
            .map(artPieceMapper::toSummary)
            .toList();
    }

    public ArtPieceResponse findById(String id) {
        return artPieceMapper.toResponse(getArtPiece(id));
    }

    public ArtPieceResponse create(ArtPieceRequest request) {
        museumService.getMuseum(request.museumId());
        ArtPiece artPieceEntity = artPieceMapper.toEntity(artPieceRepository.nextId(), request);
        ArtPiece newArtPiece = artPieceRepository.save(artPieceEntity);
        return artPieceMapper.toResponse(newArtPiece);
    }

    public ArtPieceResponse replace(String id, ArtPieceRequest request) {
        getArtPiece(id);
        ArtPiece selectedArtPiece = artPieceMapper.toEntity(id, request);
        ArtPiece savedArtPiece = artPieceRepository.save(selectedArtPiece);
        return artPieceMapper.toResponse(savedArtPiece);
    }

    public void delete(String id) {
        if (!artPieceRepository.deleteById(id)) throw new ArtPieceNotFoundException(id);
    }

    public ArtPieceResponse replaceProperty(String id, ArtPieceRequest request) {
        ArtPiece selectedArtPiece = getArtPiece(id);
        ArtPiece updated = new ArtPiece(
            selectedArtPiece.id(),
            request.museumId() != null ? request.museumId() : selectedArtPiece.museumId(),
            request.name() != null ? request.name() : selectedArtPiece.name(),
            request.author() != null ? request.author() : selectedArtPiece.author(),
            request.year() != null ? request.year() : selectedArtPiece.year(),
            request.isRestored() != null ? request.isRestored() : selectedArtPiece.isRestored(),
            request.period() != null ? request.period() : selectedArtPiece.period(),
            request.type() != null ? request.type() : selectedArtPiece.type()
        );
        ArtPiece savedArtPiece = artPieceRepository.save(updated);
        return artPieceMapper.toResponse(savedArtPiece);
    }

    public List<ArtPieceSummaryResponse> findAllByMuseum(String museumId) {
        return artPieceRepository.findByMuseumId(museumId).stream()
            .map(artPieceMapper::toSummary)
            .toList();
    }

    private ArtPiece getArtPiece(String id) {
        return artPieceRepository.findById(id).orElseThrow(() -> new ArtPieceNotFoundException(id));
    }
}
