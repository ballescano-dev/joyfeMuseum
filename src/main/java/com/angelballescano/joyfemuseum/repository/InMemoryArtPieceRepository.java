package com.angelballescano.joyfemuseum.repository;

import com.angelballescano.joyfemuseum.model.ArtPiece;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryArtPieceRepository implements ArtPieceRepository {
    private final Map<String, ArtPiece> artPieces = new ConcurrentHashMap<>();
    private final AtomicInteger sequence = new AtomicInteger();

    @Override
    public List<ArtPiece> findByMuseumId(String museumId) {
        return findAll().stream()
            .filter(artPiece -> Objects.equals(artPiece.museumId(), museumId))
            .toList();
    }

    @Override
    public List<ArtPiece> findByYear(int year) {
        return findAll().stream()
            .filter(artPiece -> artPiece.year() == year)
            .toList();
    }

    @Override
    public ArtPiece save(ArtPiece artPiece) {
        artPieces.put(artPiece.id(), artPiece);
        return artPiece;
    }

    @Override
    public Optional<ArtPiece> findById(String id) {
        return Optional.ofNullable(artPieces.get(id));
    }

    @Override
    public List<ArtPiece> findAll() {
        return artPieces.values().stream()
            .sorted(Comparator.comparing(ArtPiece::period))
            .toList();
    }

    @Override
    public boolean deleteById(String id) {
        return artPieces.remove(id) != null;
    }

    @Override
    public int count() {
        return artPieces.size();
    }

    @Override
    public String nextId() {
        return "AP%04d".formatted(sequence.incrementAndGet());
    }
}
