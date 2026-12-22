package com.angelballescano.joyfemuseum.controller;

import com.angelballescano.joyfemuseum.dto.ArtPieceSummaryResponse;
import com.angelballescano.joyfemuseum.dto.MuseumRequest;
import com.angelballescano.joyfemuseum.dto.MuseumResponse;
import com.angelballescano.joyfemuseum.dto.MuseumSummaryResponse;
import com.angelballescano.joyfemuseum.model.Country;
import com.angelballescano.joyfemuseum.service.ArtPieceService;
import com.angelballescano.joyfemuseum.service.MuseumService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/museums")
public class MuseumController {
    private final MuseumService museumService;
    private final ArtPieceService artPieceService;

    public MuseumController(MuseumService museumService, ArtPieceService artPieceService) {
        this.museumService = museumService;
        this.artPieceService = artPieceService;
    }

    @GetMapping
    public ResponseEntity<List<MuseumSummaryResponse>> findAll(@RequestParam(value = "country", required = false)Country country) {
        List<MuseumSummaryResponse> museums = museumService.findAll(country);
        return ResponseEntity.ok()
            .header("X-Total-Count", String.valueOf(museums.size()))
            .body(museums);
    }

    @GetMapping("/{id}")
    public MuseumResponse findById(@PathVariable String id) {
        return museumService.findById(id);
    }

    @GetMapping("/{id}/art-pieces")
    public ResponseEntity<List<ArtPieceSummaryResponse>> findArtPiecesByMuseum(@PathVariable String id) {
        List<ArtPieceSummaryResponse> artPieces = artPieceService.findAllByMuseum(id);
        return ResponseEntity.ok()
            .header("X-Total-Count", String.valueOf(artPieces.size()))
            .body(artPieces);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<MuseumResponse> createMuseum(@RequestBody MuseumRequest request) {
        MuseumResponse museumCreated = museumService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(museumCreated.id())
            .toUri();
        return ResponseEntity.created(location).body(museumCreated);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MuseumResponse> editMuseum(@PathVariable String id, @RequestBody MuseumRequest request) {
        return ResponseEntity.ok(museumService.replace(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMuseum(@PathVariable String id) {
        museumService.delete(id);
    }
}
