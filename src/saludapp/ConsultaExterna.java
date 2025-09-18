package saludapp;

public class ConsultaExterna extends ServicioAtencion {
    public ConsultaExterna(String motivo, Paciente p, Medico m, CentroSalud c) {
        super(motivo, p, m, c);
    }

    @Override
    public double calcularCosto() {
        return 30000;
    }

    @Override
    public String descripcion() {
        return "Consulta Externa: " + motivo;
    }
}
