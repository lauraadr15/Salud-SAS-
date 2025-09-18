package saludapp;

public abstract class Persona {
    protected String codigo;
    protected String nombres;
    protected String apellidos;

    public Persona(String codigo, String nombres, String apellidos) {
        this.codigo = codigo;
        this.nombres = nombres;
        this.apellidos = apellidos;
    }

    public String nombreCompleto() {
        return nombres + " " + apellidos;
    }

    public String getCodigo() {
        return codigo;
    }

    public abstract String tipoIdentificacion();
}
