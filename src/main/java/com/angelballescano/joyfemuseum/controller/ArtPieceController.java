package com.angelballescano.joyfemuseum.controller;

import com.angelballescano.joyfemuseum.dto.ArtPieceRequest;
import com.angelballescano.joyfemuseum.dto.ArtPieceResponse;
import com.angelballescano.joyfemuseum.dto.ArtPieceSummaryResponse;
import com.angelballescano.joyfemuseum.model.ArtPeriod;
import com.angelballescano.joyfemuseum.model.PieceType;
import com.angelballescano.joyfemuseum.service.ArtPieceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/art-pieces")
public class ArtPieceController {
    private final ArtPieceService artPieceService;

    public ArtPieceController(ArtPieceService artPieceService) {
        this.artPieceService = artPieceService;
    }

    @GetMapping
    public List<ArtPieceSummaryResponse> findAll(
        @RequestParam(value = "period", required = false) ArtPeriod period,
        @RequestParam(value = "type", required = false) PieceType type,
        @RequestParam(value = "year", required = false) Integer year
    ) {
        return artPieceService.findAll(period, type, year);
    }

    @GetMapping("/{id}")
    public ArtPieceResponse findById(@PathVariable String id) {
        return artPieceService.findById(id);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ResponseEntity<ArtPieceResponse> createArtPiece(@RequestBody ArtPieceRequest request) {
        ArtPieceResponse artPieceCreated = artPieceService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(artPieceCreated.id())
            .toUri();
        return ResponseEntity.created(location).body(artPieceCreated);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ArtPieceResponse> editArtPiece(@PathVariable String id, @RequestBody ArtPieceRequest request) {
        return ResponseEntity.ok(artPieceService.replace(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ArtPieceResponse> editArtPieceProperty(
        @PathVariable String id,
        @RequestBody ArtPieceRequest request
    ) {
        return ResponseEntity.ok(artPieceService.replaceProperty(id, request));
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteArtPiece(@PathVariable String id) {
        artPieceService.delete(id);
    }
}
