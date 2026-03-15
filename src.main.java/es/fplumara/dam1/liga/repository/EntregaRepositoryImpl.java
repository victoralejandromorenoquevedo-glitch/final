package es.fplumara.dam1.liga.repository;

import es.fplumara.dam1.liga.model.Entrega;

import java.util.List;
import java.util.Optional;

public class EntregaRepositoryImpl implements EntregaRepository {
    @Override
    public void save(Entrega e) {

    }

    @Override
    public Optional<Entrega> findById(String id) {
        return Optional.empty();
    }

    @Override
    public List<Entrega> listAll() {
        return List.of();
    }

    @Override
    public boolean existsByRetoYParticipante(String idReto, String idParticipante) {
        return false;
    }
}
