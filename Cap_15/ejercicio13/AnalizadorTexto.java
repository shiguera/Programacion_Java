import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AnalizadorTexto {
    private final String contenido;

    public AnalizadorTexto(String contenido) {
        this.contenido = contenido;
    }

    public long contarPalabras() {
        return palabras().count();
    }

    public Map<String, Long> palabrasMasFrecuentes(int n) {
        Map<String, Long> frecuencias = palabras()
                .collect(Collectors.groupingBy(p -> p, Collectors.counting()));

        // groupingBy() no garantiza ningún orden (usa HashMap por
        // defecto): para que las n palabras más frecuentes se devuelvan
        // ya ordenadas de mayor a menor frecuencia, se vuelve a recorrer
        // el resultado con un segundo stream y se recoge en un
        // LinkedHashMap, que sí conserva el orden de inserción.
        return frecuencias.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(n)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                        (a, b) -> a, LinkedHashMap::new));
    }

    public OptionalDouble longitudMediaPalabra() {
        return palabras().mapToInt(String::length).average();
    }

    public Map<Character, List<String>> palabrasPorLetraInicial() {
        return palabras()
                .distinct()
                .collect(Collectors.groupingBy(p -> p.charAt(0)));
    }

    // Produce un stream nuevo de palabras cada vez que se invoca: un
    // stream solo puede consumirse una vez, y cada método público de esta
    // clase necesita su propio recorrido independiente del texto.
    private Stream<String> palabras() {
        return Arrays.stream(contenido.split("\\s+"))
                .map(p -> p.replaceAll("[^\\p{L}]", ""))
                .filter(p -> !p.isEmpty())
                .map(String::toLowerCase);
    }
}
