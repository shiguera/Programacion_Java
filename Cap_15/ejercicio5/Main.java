import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) throws IOException {
        try (Stream<String> lineas = Files.lines(Path.of("quijote_parrafos.txt"))) {
            List<String> palabras = lineas
                    .flatMap(linea -> Arrays.stream(linea.split("\\s+")))
                    // El enunciado no lo pide explícitamente, pero sin quitar los
                    // signos de puntuación pegados a las palabras (comas, puntos...)
                    // "Mancha," y "Mancha" contarían como palabras distintas.
                    .map(palabra -> palabra.replaceAll("[^\\p{L}]", ""))
                    .filter(palabra -> !palabra.isEmpty()) // elimina palabras vacías
                    .map(String::toLowerCase)
                    .distinct()
                    .sorted()
                    .limit(20)
                    .collect(Collectors.toList());

            System.out.println(palabras);
        }
    }
}
