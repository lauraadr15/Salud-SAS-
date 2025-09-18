package saludapp;

public class Hospital extends CentroSalud {
    private int nivel;

    public Hospital(String nombre, int nivel) {
        super(nombre);
        this.nivel = nivel;
    }

    @Override
    public String descripcion() {
        return "Hospital de nivel " + nivel;
    }
}
