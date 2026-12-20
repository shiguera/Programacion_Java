import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class BuscadorPalabras {

    public static class Resultado {
        public final int lineasConCoincidencia;
        public final int totalApariciones;

        public Resultado(int lineasConCoincidencia, int totalApariciones) {
            this.lineasConCoincidencia = lineasConCoincidencia;
            this.totalApariciones = totalApariciones;
        }
    }

    public static Resultado buscar(String ruta, String palabra) throws IOException {
        String palabraBuscada = palabra.toLowerCase();
        int lineasConCoincidencia = 0;
        int totalApariciones = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(ruta, StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] palabrasLinea = linea.toLowerCase().split("[^a-záéíóúñü]+");
                int apariciones = 0;
                for (String p : palabrasLinea) {
                    if (p.equals(palabraBuscada)) {
                        apariciones++;
                    }
                }
                if (apariciones > 0) {
                    lineasConCoincidencia++;
                    totalApariciones += apariciones;
                }
            }
        }

        return new Resultado(lineasConCoincidencia, totalApariciones);
    }
}
