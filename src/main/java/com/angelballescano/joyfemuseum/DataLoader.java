package com.angelballescano.joyfemuseum;

import com.angelballescano.joyfemuseum.repository.ArtPieceRepository;
import com.angelballescano.joyfemuseum.repository.MuseumRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements ApplicationRunner {
    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final MuseumRepository museums;
    private final ArtPieceRepository artPieces;

    public DataLoader(MuseumRepository museums, ArtPieceRepository artPieces) {
        this.museums = museums;
        this.artPieces = artPieces;
    }

    @Override
    public void run(ApplicationArguments args) {
        SampleData.loadData(museums, artPieces);
        log.info("Datos de ejemplo cargados: {} museos y {} obras", museums.count(), artPieces.count());
    }
}
