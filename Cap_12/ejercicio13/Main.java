import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Agenda agenda = new Agenda("contactos.csv");

        try {
            agenda.cargar();
        } catch (IOException e) {
            System.out.println("Error al cargar la agenda: " + e.getMessage());
            return;
        }

        Scanner teclado = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println();
            System.out.println("--- Agenda de contactos ---");
            System.out.println("1. Añadir contacto");
            System.out.println("2. Listar todos los contactos");
            System.out.println("3. Buscar por nombre");
            System.out.println("4. Eliminar por nombre");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            String opcion = teclado.nextLine().trim();

            switch (opcion) {
                case "1" -> {
                    System.out.print("Nombre: ");
                    String nombre = teclado.nextLine();
                    System.out.print("Teléfono: ");
                    String telefono = teclado.nextLine();
                    System.out.print("Email: ");
                    String email = teclado.nextLine();
                    agenda.anadir(new Contacto(nombre, telefono, email));
                    System.out.println("Contacto añadido.");
                }
                case "2" -> {
                    List<Contacto> todos = agenda.listarTodos();
                    if (todos.isEmpty()) {
                        System.out.println("La agenda está vacía.");
                    } else {
                        for (Contacto c : todos) {
                            System.out.println(c);
                        }
                    }
                }
                case "3" -> {
                    System.out.print("Nombre a buscar: ");
                    String nombreBuscado = teclado.nextLine();
                    List<Contacto> encontrados = agenda.buscarPorNombre(nombreBuscado);
                    if (encontrados.isEmpty()) {
                        System.out.println("No se ha encontrado ningún contacto con ese nombre.");
                    } else {
                        for (Contacto c : encontrados) {
                            System.out.println(c);
                        }
                    }
                }
                case "4" -> {
                    System.out.print("Nombre a eliminar: ");
                    String nombreAEliminar = teclado.nextLine();
                    boolean eliminado = agenda.eliminarPorNombre(nombreAEliminar);
                    System.out.println(eliminado
                            ? "Contacto eliminado."
                            : "No se ha encontrado ningún contacto con ese nombre.");
                }
                case "5" -> salir = true;
                default -> System.out.println("Opción no válida.");
            }
        }

        try {
            agenda.guardar();
            System.out.println("Agenda guardada en contactos.csv");
        } catch (IOException e) {
            System.out.println("Error al guardar la agenda: " + e.getMessage());
        }

        teclado.close();
    }
}
