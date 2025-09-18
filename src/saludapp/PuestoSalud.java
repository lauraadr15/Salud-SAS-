package saludapp;

public class PuestoSalud extends CentroSalud {
    public PuestoSalud(String nombre) {
        super(nombre);
    }

    @Override
    public String descripcion() {
        return "Puesto de salud rural con atención básica";
    }
}
