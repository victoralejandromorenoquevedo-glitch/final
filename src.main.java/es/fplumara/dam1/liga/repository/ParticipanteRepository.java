package es.fplumara.dam1.liga.repository;

import es.fplumara.dam1.liga.model.Entrega;
import es.fplumara.dam1.liga.model.Participante;

import java.util.List;
import java.util.Optional;

public interface ParticipanteRepository {
    void save (Participante p);
    Optional<Participante> findById (String id);
    List<Participante> listAll();
}
