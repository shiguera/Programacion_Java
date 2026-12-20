import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) throws IOException {
        List<Ciudad> ciudades;
        try (Stream<String> lineas = Files.lines(Path.of("temperaturas.txt"))) {
            ciudades = lineas
                    .map(Main::aCiudad)
                    .collect(Collectors.toList());
        }

        // Calcular la media requiere haber leído ya todas las líneas, así
        // que no puede formar parte del mismo pipeline de Files.lines():
        // un stream solo puede consumirse una vez.
        double media = ciudades.stream()
                .mapToDouble(Ciudad::temperatura)
                .average()
                .orElse(0.0);
        System.out.println("Temperatura media: " + media);

        Map<String, Double> porEncimaDeLaMedia = ciudades.stream()
                .filter(c -> c.temperatura() > media)
                .sorted(Comparator.comparingDouble(Ciudad::temperatura).reversed())
                // Se usa LinkedHashMap::new como "map factory" para que el
                // mapa resultante conserve el orden de temperatura
                // descendente ya calculado por sorted(); con la fábrica por
                // defecto de toMap() (HashMap) ese orden se perdería.
                .collect(Collectors.toMap(Ciudad::nombre, Ciudad::temperatura,
                        (a, b) -> a, LinkedHashMap::new));

        System.out.println("Ciudades por encima de la media: " + porEncimaDeLaMedia);
    }

    private static Ciudad aCiudad(String linea) {
        String[] partes = linea.split(";");
        return new Ciudad(partes[0], Double.parseDouble(partes[1]));
    }
}
