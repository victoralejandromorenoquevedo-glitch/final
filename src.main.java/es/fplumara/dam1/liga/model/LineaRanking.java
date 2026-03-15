package es.fplumara.dam1.liga.model;

public class LineaRanking {
    private String idParticipante;
    private String nombre;
    private String equipo;
    private int puntos;

    public LineaRanking(String idParticipante, String nombre, String equipo, int puntos) {
        this.idParticipante = idParticipante;
        this.nombre = nombre;
        this.equipo = equipo;
        this.puntos = puntos;
    }

    public String getIdParticipante() {
        return idParticipante;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEquipo() {
        return equipo;
    }

    public int getPuntos() {
        return puntos;
    }
}
