import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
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

        Map<String, Long> numeroPorGrupo = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::grupo, Collectors.counting()));
        System.out.println("Número de alumnos por grupo: " + numeroPorGrupo);

        Map<String, Optional<Double>> notaMaxPorGrupo = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::grupo,
                        Collectors.mapping(Alumno::nota, Collectors.maxBy(Comparator.naturalOrder()))));
        System.out.println("Nota máxima por grupo: " + notaMaxPorGrupo);

        Map<String, Optional<Alumno>> mejorAlumnoPorGrupo = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::grupo,
                        Collectors.maxBy(Comparator.comparingDouble(Alumno::nota))));

        System.out.println("Alumno con mayor nota por grupo:");
        mejorAlumnoPorGrupo.forEach((grupo, alumno) ->
                alumno.ifPresent(a -> System.out.println("  " + grupo + ": " + a.nombre() + " (" + a.nota() + ")")));
    }
}
