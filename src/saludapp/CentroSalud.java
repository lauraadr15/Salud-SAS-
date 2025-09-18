package saludapp;

public abstract class CentroSalud {
    protected String nombre;

    public CentroSalud(String nombre) {
        this.nombre = nombre;
    }

    public abstract String descripcion();

    @Override
    public String toString() {
        return nombre + " - " + descripcion();
    }
}
