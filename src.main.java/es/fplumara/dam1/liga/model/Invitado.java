package es.fplumara.dam1.liga.model;

public class Invitado extends Participante{
    private String empresa;

    public Invitado(String id, String equipo, String nombre, String empresa) {
        super(id, equipo, nombre);
        this.empresa = empresa;
    }

    public String getEmpresa() {
        return empresa;
    }
}
