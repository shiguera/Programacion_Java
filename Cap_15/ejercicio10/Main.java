import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        // Suma del 1 al 100
        int suma = IntStream.rangeClosed(1, 100).sum();
        System.out.println("Suma 1..100: " + suma); // 5050

        // Media de los cuadrados del 1 al 10
        double mediaCuadrados = IntStream.rangeClosed(1, 10)
                .map(n -> n * n)
                .average()
                .orElse(0.0);
        System.out.println("Media de los cuadrados 1..10: " + mediaCuadrados); // 38.5

        // Primo más grande menor que 100
        int primoMasGrande = IntStream.range(2, 100)
                .filter(Main::esPrimo)
                .max()
                .orElse(-1);
        System.out.println("Primo más grande menor que 100: " + primoMasGrande); // 97

        // Estadísticas completas de las notas de los alumnos del Ejercicio 15.7
        List<Alumno> alumnos = List.of(
            new Alumno("Ana", "A", 7.5),
            new Alumno("Luis", "A", 4.0),
            new Alumno("Eva", "A", 8.2),
            new Alumno("Carlos", "B", 5.0),
            new Alumno("David", "B", 3.5),
            new Alumno("Marta", "B", 9.1),
            new Alumno("Pedro", "B", 6.0),
            new Alumno("Sara", "C", 2.5),
            new Alumno("Juan", "C", 5.5),
            new Alumno("Elena", "C", 7.0)
        );

        DoubleSummaryStatistics estadisticas = alumnos.stream()
                .mapToDouble(Alumno::nota)
                .summaryStatistics();

        System.out.println("Estadísticas de notas:");
        System.out.println("  Count: " + estadisticas.getCount());
        System.out.println("  Sum: " + estadisticas.getSum());
        System.out.println("  Min: " + estadisticas.getMin());
        System.out.println("  Max: " + estadisticas.getMax());
        System.out.println("  Average: " + estadisticas.getAverage());
    }

    private static boolean esPrimo(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
