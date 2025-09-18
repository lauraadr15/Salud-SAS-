package saludapp;

public class Clinica extends CentroSalud {
    public Clinica(String nombre) {
        super(nombre);
    }

    @Override
    public String descripcion() {
        return "Clínica privada con servicios especializados";
    }
}
