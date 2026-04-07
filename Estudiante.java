public class Estudiante extends Persona {
    private String cursoInscrito;

    public Estudiante(String nombre, String identificacion, String correo, String cursoInscrito) {
        super(nombre, identificacion, correo);
        this.cursoInscrito = cursoInscrito;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("-- ESTUDIANTE --");
        System.out.println("Nombre: " + nombre);
        System.out.println("Identificacion: " + identificacion);
        System.out.println("Correo: " + correo);
        System.out.println("Curso inscrito: " + cursoInscrito);
    }
}
