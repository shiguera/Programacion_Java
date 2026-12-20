public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.registrarSocio(new Socio(1, "Ana"));
        biblioteca.registrarSocio(new Socio(2, "Luis"));

        biblioteca.añadirLibro(new Libro("978-84-376-0494-7", "Don Quijote de la Mancha", "Cervantes"));
        biblioteca.añadirLibro(new Libro("978-84-204-8188-7", "Cien años de soledad", "García Márquez"));
        biblioteca.añadirLibro(new Libro("978-84-663-6165-50", "La casa de los espíritus", "Allende"));

        biblioteca.prestar("978-84-376-0494-7", 1);
        biblioteca.prestar("978-84-204-8188-7", 1);
        biblioteca.prestar("978-84-663-6165-50", 2);

        System.out.println("Préstamos de Ana (id 1):");
        for (var libro : biblioteca.listarPrestamosPorSocio(1)) {
            System.out.println("  " + libro.titulo());
        }

        System.out.println("Préstamos de Luis (id 2):");
        for (var libro : biblioteca.listarPrestamosPorSocio(2)) {
            System.out.println("  " + libro.titulo());
        }

        biblioteca.devolver("978-84-376-0494-7");
        System.out.println("Tras la devolución, préstamos de Ana:");
        for (var libro : biblioteca.listarPrestamosPorSocio(1)) {
            System.out.println("  " + libro.titulo());
        }

        // Casos de error controlados:
        try {
            biblioteca.prestar("978-84-204-8188-7", 2); // ya está prestado a Ana
        } catch (IllegalStateException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        try {
            biblioteca.prestar("isbn-inexistente", 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        try {
            biblioteca.prestar("978-84-376-0494-7", 99); // socio inexistente
        } catch (IllegalArgumentException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
    }
}
