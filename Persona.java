public abstract class Persona {
    protected String nombre;
    protected String identificacion;
    protected String correo;

    public Persona(String nombre, String identificacion, String correo) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.correo = correo;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public abstract void mostrarInformacion();
}
