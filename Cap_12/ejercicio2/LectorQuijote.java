import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class LectorQuijote {

    public static EstadisticasTexto analizar(String ruta) throws IOException {
        int numeroLineas = 0;
        int numeroPalabras = 0;
        String lineaMasLarga = "";
        int numeroLineaMasLarga = 0;

        try (BufferedReader br = new BufferedReader(
                new FileReader(ruta, StandardCharsets.UTF_8))) {

            String linea;
            while ((linea = br.readLine()) != null) {
                numeroLineas++;

                String recortada = linea.trim();
                if (!recortada.isEmpty()) {
                    // split con "\\s+" evita contar palabras vacías si hay
                    // varios espacios seguidos.
                    numeroPalabras += recortada.split("\\s+").length;
                }

                if (linea.length() > lineaMasLarga.length()) {
                    lineaMasLarga = linea;
                    numeroLineaMasLarga = numeroLineas;
                }
            }
        }

        return new EstadisticasTexto(numeroLineas, numeroPalabras, lineaMasLarga, numeroLineaMasLarga);
    }
}
