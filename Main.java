import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Persona> personas = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Registrar Estudiante");
            System.out.println("2. Registrar Instructor");
            System.out.println("3. Buscar persona por ID");
            System.out.println("4. Mostrar todas las personas");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    registrarEstudiante();
                    break;
                case 2:
                    registrarInstructor();
                    break;
                case 3:
                    buscarPorId();
                    break;
                case 4:
                    mostrarTodos();
                    break;
                case 0:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    static void registrarEstudiante() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Identificacion: ");
        String id = sc.nextLine();
        System.out.print("Correo: ");
        String correo = sc.nextLine();
        System.out.print("Curso inscrito: ");
        String curso = sc.nextLine();

        if (nombre.isEmpty() || id.isEmpty() || correo.isEmpty() || curso.isEmpty()) {
            System.out.println("Todos los campos son obligatorios.");
            return;
        }

        if (existeId(id)) {
            System.out.println("Ya existe una persona con esa identificacion.");
            return;
        }

        personas.add(new Estudiante(nombre, id, correo, curso));
        System.out.println("Estudiante registrado correctamente.");
    }

    static void registrarInstructor() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Identificacion: ");
        String id = sc.nextLine();
        System.out.print("Correo: ");
        String correo = sc.nextLine();
        System.out.print("Especialidad: ");
        String especialidad = sc.nextLine();

        if (nombre.isEmpty() || id.isEmpty() || correo.isEmpty() || especialidad.isEmpty()) {
            System.out.println("Todos los campos son obligatorios.");
            return;
        }

        if (existeId(id)) {
            System.out.println("Ya existe una persona con esa identificacion.");
            return;
        }

        personas.add(new Instructor(nombre, id, correo, especialidad));
        System.out.println("Instructor registrado correctamente.");
    }

    static void buscarPorId() {
        System.out.print("Ingrese la identificacion: ");
        String id = sc.nextLine();

        for (Persona p : personas) {
            if (p.getIdentificacion().equals(id)) {
                p.mostrarInformacion();
                return;
            }
        }
        System.out.println("No se encontro ninguna persona con esa identificacion.");
    }

    static void mostrarTodos() {
        if (personas.isEmpty()) {
            System.out.println("No hay personas registradas.");
            return;
        }
        System.out.println("\n=== LISTA DE PERSONAS ===");
        for (Persona p : personas) {
            p.mostrarInformacion();
            System.out.println();
        }
    }

    static boolean existeId(String id) {
        for (Persona p : personas) {
            if (p.getIdentificacion().equals(id)) {
                return true;
            }
        }
        return false;
    }
}
