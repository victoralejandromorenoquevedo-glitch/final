package es.fplumara.dam1.liga.repository;

import es.fplumara.dam1.liga.model.Entrega;

import java.util.List;
import java.util.Optional;

public interface EntregaRepository {
void save (Entrega e);
Optional<Entrega> findById (String id);
List<Entrega> listAll();
boolean existsByRetoYParticipante(String idReto, String idParticipante);
}

