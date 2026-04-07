public class Instructor extends Persona {
    private String especialidad;

    public Instructor(String nombre, String identificacion, String correo, String especialidad) {
        super(nombre, identificacion, correo);
        this.especialidad = especialidad;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("-- INSTRUCTOR --");
        System.out.println("Nombre: " + nombre);
        System.out.println("Identificacion: " + identificacion);
        System.out.println("Correo: " + correo);
        System.out.println("Especialidad: " + especialidad);
    }
}
