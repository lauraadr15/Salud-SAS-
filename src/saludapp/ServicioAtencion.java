package saludapp;

public abstract class ServicioAtencion {
    protected String motivo;
    protected Paciente paciente;
    protected Medico medico;
    protected CentroSalud centro;

    public ServicioAtencion(String motivo, Paciente paciente, Medico medico, CentroSalud centro) {
        this.motivo = motivo;
        this.paciente = paciente;
        this.medico = medico;
        this.centro = centro;
    }

    public abstract double calcularCosto();
    public abstract String descripcion();

    @Override
    public String toString() {
        return descripcion() + " | Paciente: " + paciente.nombreCompleto() +
               " | Médico: " + medico.nombreCompleto() +
               " | Centro: " + centro +
               " | Costo: " + calcularCosto();
    }

    public Paciente getPaciente() { return paciente; }
    public Medico getMedico() { return medico; }
    public CentroSalud getCentro() { return centro; }
}
