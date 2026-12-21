package com.angelballescano.joyfemuseum.repository;

import com.angelballescano.joyfemuseum.model.Country;
import com.angelballescano.joyfemuseum.model.Museum;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class InMemoryMuseumRepository implements MuseumRepository {
    private final Map<String, Museum> museums = new ConcurrentHashMap<>();
    private final AtomicInteger sequence = new AtomicInteger();

    @Override
    public List<Museum> findByCountry(Country country) {
        return findAll().stream()
            .filter(museum -> museum.country() == country)
            .toList();
    }

    @Override
    public Museum save(Museum museum) {
        museums.put(museum.id(), museum);
        return museum;
    }

    @Override
    public Optional<Museum> findById(String id) {
        return Optional.ofNullable(museums.get(id));
    }

    @Override
    public List<Museum> findAll() {
        return museums.values().stream()
            .sorted(Comparator.comparing(Museum::id))
            .toList();
    }

    @Override
    public boolean deleteById(String id) {
        return museums.remove(id) != null;
    }

    @Override
    public int count() {
        return museums.size();
    }

    @Override
    public String nextId() {
        return "M%04d".formatted(sequence.incrementAndGet());
    }
}
