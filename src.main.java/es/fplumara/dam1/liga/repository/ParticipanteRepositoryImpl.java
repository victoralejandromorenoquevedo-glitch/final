package es.fplumara.dam1.liga.repository;

import es.fplumara.dam1.liga.model.Participante;

import java.util.*;

public class ParticipanteRepositoryImpl implements ParticipanteRepository {
    Map<String, Participante> datos = new HashMap<>();
    @Override
    public void save(Participante p) {
        datos.put(p.getId(), p);
    }

    @Override
    public Optional<Participante> findById(String id) {
        if (datos.containsKey(id)){
            return Optional.of(datos.get(id));
        } else {
            return Optional.empty();
        }
    }

    @Override
    public List<Participante> listAll() {
        return new ArrayList<>(datos.values());
    }
}
