package es.fplumara.dam1.liga.model;

public abstract class Participante {
    private String id;
    private String nombre;
    private String equipo;

    public Participante(String id, String equipo, String nombre) {
        this.id = id;
        this.equipo = equipo;
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEquipo() {
        return equipo;
    }
}
