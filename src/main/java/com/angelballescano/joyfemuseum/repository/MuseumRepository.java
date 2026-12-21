package com.angelballescano.joyfemuseum.repository;

import com.angelballescano.joyfemuseum.model.Country;
import com.angelballescano.joyfemuseum.model.Museum;

import java.util.List;

public interface MuseumRepository extends Repository<Museum, String> {
    public List<Museum> findByCountry(Country country);
}
