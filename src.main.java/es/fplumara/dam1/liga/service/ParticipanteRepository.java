package es.fplumara.dam1.liga.service;

import es.fplumara.dam1.liga.model.Entrega;
import es.fplumara.dam1.liga.model.LineaRanking;
import es.fplumara.dam1.liga.model.Participante;

import java.util.List;
import java.util.Set;

public class ParticipanteRepository implements LigaService{
    @Override
    public void registratParticipante(Participante p) {

    }

    @Override
    public void registrarEntrega(Entrega e) {

    }

    @Override
    public List<LineaRanking> ranking() {
        return List.of();
    }

    @Override
    public Set<String> equiposParticipantes() {
        return Set.of();
    }
}
