package com.angelballescano.joyfemuseum.mapper;

import com.angelballescano.joyfemuseum.dto.MuseumRequest;
import com.angelballescano.joyfemuseum.dto.MuseumResponse;
import com.angelballescano.joyfemuseum.dto.MuseumSummaryResponse;
import com.angelballescano.joyfemuseum.model.Museum;
import org.springframework.stereotype.Component;

@Component
public class MuseumMapper {
    public Museum toEntity(String id, MuseumRequest request) {
        return new Museum(id, request.name(), request.country(), request.openingDate(), request.ticketPrice());
    }

    public MuseumResponse toResponse(Museum museum) {
        return new MuseumResponse(museum.id(), museum.name(), museum.country(), museum.openingDate(), museum.ticketPrice());
    }

    public MuseumSummaryResponse toSummary(Museum museum) {
        return new MuseumSummaryResponse(museum.id(), museum.name());
    }
}
