import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws IOException {
        Map<String, Integer> frecuencias = new HashMap<>();

        try (BufferedReader lector = new BufferedReader(new FileReader("quijote_parrafos.txt"))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                // Sin distinguir mayúsculas/minúsculas y eliminando signos
                // de puntuación: solo letras (incluidas las acentuadas) y
                // espacios sobreviven a la sustitución.
                String limpia = linea.toLowerCase().replaceAll("[^a-záéíóúñü\\s]", " ");
                for (String palabra : limpia.split("\\s+")) {
                    if (!palabra.isEmpty()) {
                        frecuencias.put(palabra, frecuencias.getOrDefault(palabra, 0) + 1);
                    }
                }
            }
        }

        List<Map.Entry<String, Integer>> entradas = new ArrayList<>(frecuencias.entrySet());
        entradas.sort(new ComparadorPorFrecuenciaDescendente());

        System.out.println("Las 10 palabras más frecuentes:");
        for (int i = 0; i < Math.min(10, entradas.size()); i++) {
            Map.Entry<String, Integer> entrada = entradas.get(i);
            System.out.println("  " + entrada.getKey() + ": " + entrada.getValue());
        }
    }
}

class ComparadorPorFrecuenciaDescendente implements Comparator<Map.Entry<String, Integer>> {
    @Override
    public int compare(Map.Entry<String, Integer> e1, Map.Entry<String, Integer> e2) {
        return e2.getValue() - e1.getValue();
    }
}
