import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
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

        List<Alumno> aprobados = alumnos.stream()
                .filter(a -> a.nota() >= 5)
                .sorted(Comparator.comparingDouble(Alumno::nota).reversed())
                .collect(Collectors.toList());
        System.out.println("Aprobados (nota desc): ");
        aprobados.forEach(a -> System.out.println("  " + a.nombre() + " - " + a.nota()));

        Map<String, List<Alumno>> porGrupo = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::grupo));
        System.out.println("Agrupados por grupo: " + porGrupo.keySet());

        Map<String, Double> mediaPorGrupo = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::grupo, Collectors.averagingDouble(Alumno::nota)));
        System.out.println("Media por grupo: " + mediaPorGrupo);

        String nombres = alumnos.stream()
                .map(Alumno::nombre)
                .collect(Collectors.joining(", "));
        System.out.println("Nombres: " + nombres);
    }
}
