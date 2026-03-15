package es.fplumara.dam1.liga.service;

import es.fplumara.dam1.liga.model.Entrega;
import es.fplumara.dam1.liga.model.LineaRanking;
import es.fplumara.dam1.liga.model.Participante;
import java.util.List;
import java.util.Set;

public interface LigaService {
    void registratParticipante (Participante p);
    void registrarEntrega(Entrega e);
    List<LineaRanking> ranking();
    Set<String> equiposParticipantes();
}
