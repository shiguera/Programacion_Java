import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        List<Alumno> alumnos = List.of(
            new Alumno("Ana", "A", 7.5),
            new Alumno("Luis", "A", 4.0),
            new Alumno("Eva", "A", 8.2)
        );

        // 1) Imprimir la nota si existe
        buscarAlumno(alumnos, "Ana")
                .ifPresent(a -> System.out.println("Nota de Ana: " + a.nota()));

        // 2) Devolver -1.0 si no existe, usando orElse()
        double notaPedro = buscarAlumno(alumnos, "Pedro")
                .map(Alumno::nota)
                .orElse(-1.0);
        System.out.println("Nota de Pedro: " + notaPedro); // -1.0

        // 3) Lanzar IllegalArgumentException si no existe, usando orElseThrow()
        try {
            Alumno desconocido = buscarAlumno(alumnos, "Marta")
                    .orElseThrow(() -> new IllegalArgumentException("No existe el alumno Marta"));
            System.out.println(desconocido);
        } catch (IllegalArgumentException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        // 4) map() + filter(): la nota solo si el alumno está aprobado
        Optional<Double> notaLuisSiAprobado = buscarAlumno(alumnos, "Luis")
                .map(Alumno::nota)
                .filter(nota -> nota >= 5);
        System.out.println("Nota de Luis si aprobado: " + notaLuisSiAprobado); // Optional.empty (4.0 < 5)

        Optional<Double> notaEvaSiAprobada = buscarAlumno(alumnos, "Eva")
                .map(Alumno::nota)
                .filter(nota -> nota >= 5);
        System.out.println("Nota de Eva si aprobada: " + notaEvaSiAprobada); // Optional[8.2]
    }

    private static Optional<Alumno> buscarAlumno(List<Alumno> lista, String nombre) {
        return lista.stream()
                .filter(a -> a.nombre().equals(nombre))
                .findFirst();
    }
}
