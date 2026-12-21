package com.angelballescano.joyfemuseum.model;

import java.time.LocalDate;

public record Museum(String id, String name, Country country, LocalDate openingDate, double ticketPrice) { }
