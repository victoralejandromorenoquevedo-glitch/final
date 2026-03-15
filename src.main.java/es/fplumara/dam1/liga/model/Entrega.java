package es.fplumara.dam1.liga.model;

public class Entrega {
    private String id;
    private String idReto;
    private String idParticipante;
    private int dificultad;
    private int calidad;

    public Entrega(String id, String idReto, String idParticipante, int calidad, int dificultad) {
        this.id = id;
        this.idReto = idReto;
        this.idParticipante = idParticipante;
        this.calidad = calidad;
        this.dificultad = dificultad;
    }

    public String getId() {
        return id;
    }

    public String getIdReto() {
        return idReto;
    }

    public String getIdParticipante() {
        return idParticipante;
    }

    public int getDificultad() {
        return dificultad;
    }

    public int getCalidad() {
        return calidad;
    }

    public int getPuntosBase(){
        int valor = 0;
        if (dificultad >= 1 && dificultad <= 5 && calidad >= 1 && calidad <= 10){
            valor = dificultad + calidad;
        }
        return valor;
    }
}

