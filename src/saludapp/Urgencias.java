package saludapp;

public class Urgencias extends ServicioAtencion {
    public Urgencias(String motivo, Paciente p, Medico m, CentroSalud c) {
        super(motivo, p, m, c);
    }

    @Override
    public double calcularCosto() {
        return 80000;
    }

    @Override
    public String descripcion() {
        return "Urgencia: " + motivo;
    }
}
