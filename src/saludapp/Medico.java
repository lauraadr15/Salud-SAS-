package saludapp;

public class Medico extends Persona {
    public static Object codigo;
    private String registroProfesional;

    public Medico(String codigo, String nombres, String apellidos, String registroProfesional) {
        super(codigo, nombres, apellidos);
        this.registroProfesional = registroProfesional;
    }

    @Override
    public String tipoIdentificacion() {
        return "Médico con registro: " + registroProfesional;
    }

    @Override
    public String toString() {
        return "Médico: " + nombreCompleto() + " - Registro: " + registroProfesional;
    }

    public void setRegistroProfesional(String registro) {
        this.registroProfesional = registro;
    }
}
