package saludapp;

public class Paciente extends Persona {
    public static final String codigo = null;
    private String direccion;

    public Paciente(String codigo, String nombres, String apellidos, String direccion) {
        super(codigo, nombres, apellidos);
        this.direccion = direccion;
    }

    @Override
    public String tipoIdentificacion() {
        return "Paciente con código: " + codigo;
    }

    @Override
    public String toString() {
        return "Paciente: " + nombreCompleto() + " (" + codigo + "), Dir: " + direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}
