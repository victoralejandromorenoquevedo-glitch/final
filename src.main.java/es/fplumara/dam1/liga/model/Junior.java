package es.fplumara.dam1.liga.model;

public class Junior extends Participante implements Bonificable{
    private String curso;
    private NivelInsignia nivelInsignia;

    public Junior(String id, String equipo, String nombre, String curso, NivelInsignia nivelInsignia) {
        super(id, equipo, nombre);
        this.curso = curso;
        this.nivelInsignia = nivelInsignia;
    }

    public String getCurso() {
        return curso;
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
