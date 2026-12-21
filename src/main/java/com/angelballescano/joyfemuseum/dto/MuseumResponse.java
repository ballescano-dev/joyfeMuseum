package com.angelballescano.joyfemuseum.dto;

import com.angelballescano.joyfemuseum.model.Country;

import java.time.LocalDate;

public record MuseumResponse(String id, String name, Country country, LocalDate openingDate, double ticketPrice) { }
