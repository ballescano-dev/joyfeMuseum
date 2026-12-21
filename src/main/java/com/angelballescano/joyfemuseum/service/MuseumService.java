package com.angelballescano.joyfemuseum.service;

import com.angelballescano.joyfemuseum.dto.MuseumRequest;
import com.angelballescano.joyfemuseum.dto.MuseumResponse;
import com.angelballescano.joyfemuseum.dto.MuseumSummaryResponse;
import com.angelballescano.joyfemuseum.exception.MuseumHasArtPiecesException;
import com.angelballescano.joyfemuseum.exception.MuseumNotFoundException;
import com.angelballescano.joyfemuseum.mapper.MuseumMapper;
import com.angelballescano.joyfemuseum.model.Country;
import com.angelballescano.joyfemuseum.model.Museum;
import com.angelballescano.joyfemuseum.repository.MuseumRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MuseumService {
    private final MuseumRepository museumRepository;
    private final MuseumMapper museumMapper;
    private final ArtPieceService artPieceService;

    public MuseumService(MuseumRepository museumRepository, MuseumMapper museumMapper, ArtPieceService artPieceService) {
        this.museumRepository = museumRepository;
        this.museumMapper = museumMapper;
        this.artPieceService = artPieceService;
    }

    public List<MuseumSummaryResponse> findAll(Country country) {
        return museumRepository.findAll().stream()
            .filter(museum -> museum.country() == country || country == null)
            .map(museumMapper::toSummary)
            .toList();
    }

    public MuseumResponse findById(String id) {
        return museumMapper.toResponse(getMuseum(id));
    }

    public MuseumResponse create(MuseumRequest request) {
//        TODO: comprobar que el museo no existe
        Museum museumEntity = museumMapper.toEntity(museumRepository.nextId(), request);
        Museum newMuseum = museumRepository.save(museumEntity);
        return museumMapper.toResponse(newMuseum);
    }

    public MuseumResponse replace(String id, MuseumRequest request) {
        getMuseum(id);
        Museum selectedMuseum = museumMapper.toEntity(id, request);
        Museum savedMuseum = museumRepository.save(selectedMuseum);
        return museumMapper.toResponse(savedMuseum);
    }

    public void delete(String id) {
        if (artPieceService.findAllByMuseum(id).size() > 0) throw new MuseumHasArtPiecesException(id);
        if (!museumRepository.deleteById(id)) throw new MuseumNotFoundException(id);
    }

    private Museum getMuseum(String id) {
        return museumRepository.findById(id).orElseThrow(() -> new MuseumNotFoundException(id));
    }
}
