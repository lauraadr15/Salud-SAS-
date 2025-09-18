package saludapp;

public class Vacunacion extends ServicioAtencion {
    public Vacunacion(String motivo, Paciente p, Medico m, CentroSalud c) {
        super(motivo, p, m, c);
    }

    @Override
    public double calcularCosto() {
        return 15000;
    }

    @Override
    public String descripcion() {
        return "Vacunación: " + motivo;
    }
}
