package com.angelballescano.joyfemuseum;

import com.angelballescano.joyfemuseum.model.*;
import com.angelballescano.joyfemuseum.repository.ArtPieceRepository;
import com.angelballescano.joyfemuseum.repository.MuseumRepository;

import java.time.LocalDate;

public final class SampleData {
    public static void loadData(MuseumRepository museumRepository, ArtPieceRepository artPieceRepository) {
        museumRepository.save(new Museum(
            museumRepository.nextId(),
            "Museo del Prado",
            Country.ESP,
            LocalDate.of(1819, 11, 19),
            10
        ));
        museumRepository.save(new Museum(
            museumRepository.nextId(),
            "Museo del Louvre",
            Country.FRA,
            LocalDate.of(1793, 11, 8),
            12.4
        ));
        museumRepository.save(new Museum(
            museumRepository.nextId(),
            "Galería Borghese",
            Country.ITA,
            LocalDate.of(1903, 1, 1),
            20
        ));
        museumRepository.save(new Museum(
            museumRepository.nextId(),
            "Museos Vaticanos",
            Country.ITA,
            LocalDate.of(1771, 1, 1),
            20
        ));
        museumRepository.save(new Museum(
            museumRepository.nextId(),
            "Galería de la Academia de Florencia",
            Country.ITA,
            LocalDate.of(1784, 1, 1),
            15
        ));
        museumRepository.save(new Museum(
            museumRepository.nextId(),
            "MoMA",
            Country.USA,
            LocalDate.of(1929, 11, 7),
            22
        ));
        artPieceRepository.save(new ArtPiece(
            artPieceRepository.nextId(),
            "M0001",
            "Las Meninas",
            "Diego de Velázquez",
            1656,
            true,
            ArtPeriod.BAROQUE,
            PieceType.PICTURE
        ));
        artPieceRepository.save(new ArtPiece(
            artPieceRepository.nextId(),
            "M0002",
            "La Venus de Milo",
            "Alejandro de Antioquía",
            -130,
            true,
            ArtPeriod.ANCIENT_HISTORY,
            PieceType.SCULPTURE
        ));
        artPieceRepository.save(new ArtPiece(
            artPieceRepository.nextId(),
            "M0002",
            "La Gioconda",
            "Leonardo Da Vinci",
            1519,
            true,
            ArtPeriod.RENAISSANCE,
            PieceType.PICTURE
        ));
        artPieceRepository.save(new ArtPiece(
            artPieceRepository.nextId(),
            "M0003",
            "El rapto de Proserpina",
            "Gian Lorenzo Bernini",
            1622,
            true,
            ArtPeriod.BAROQUE,
            PieceType.SCULPTURE
        ));
        artPieceRepository.save(new ArtPiece(
            artPieceRepository.nextId(),
            "M0004",
            "La escuela de Atenas",
            "Rafael Sanzio",
            1511,
            true,
            ArtPeriod.RENAISSANCE,
            PieceType.PICTURE
        ));
        artPieceRepository.save(new ArtPiece(
            artPieceRepository.nextId(),
            "M0004",
            "Laocoonte y sus hijos",
            "Agesandro, Polídoro y Ateneodoro de Rodas",
            100,
            true,
            ArtPeriod.ANCIENT_HISTORY,
            PieceType.SCULPTURE
        ));
        artPieceRepository.save(new ArtPiece(
            artPieceRepository.nextId(),
            "M0005",
            "David",
            "Miguel Ángel",
            1504,
            true,
            ArtPeriod.RENAISSANCE,
            PieceType.SCULPTURE
        ));
    }
}
