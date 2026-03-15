package es.fplumara.dam1.liga.model;

public class Mentor extends Participante implements Bonificable{
    String area;
    NivelInsignia nivelInsignia;

    public Mentor(String id, String equipo, String nombre, String area, NivelInsignia nivelInsignia) {
        super(id, equipo, nombre);
        this.area = area;
        this.nivelInsignia = nivelInsignia;
    }

    public String getArea() {
        return area;
    }

    public NivelInsignia getNivelInsignia() {
        return nivelInsignia;
    }

    @Override
    public int getBonus() {
        if (nivelInsignia.equals(NivelInsignia.BRONCE)) {
            return 0;
        }else if (nivelInsignia.equals(NivelInsignia.PLATA)){
            return 2;
        }else if(nivelInsignia.equals(NivelInsignia.ORO)) {
            return 4;
        }else{
            return 0;
        }
    }
}
