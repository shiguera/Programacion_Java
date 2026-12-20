import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    private static List<Ciudad> leerCiudades(String ruta) throws IOException {
        List<Ciudad> ciudades = new ArrayList<>();
        try (Scanner scanner = new Scanner(new FileReader(ruta, StandardCharsets.UTF_8))) {
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine().trim();
                if (linea.isEmpty()) {
                    continue;
                }
                String[] campos = linea.split(";");
                ciudades.add(new Ciudad(campos[0], Double.parseDouble(campos[1])));
            }
        }
        return ciudades;
    }

    public static void main(String[] args) {
        List<Ciudad> ciudades;
        try {
            ciudades = leerCiudades("temperaturas.txt");
        } catch (IOException e) {
            System.out.println("Error al leer temperaturas.txt: " + e.getMessage());
            return;
        }

        double suma = 0.0;
        double maxima = Double.NEGATIVE_INFINITY;
        double minima = Double.POSITIVE_INFINITY;
        for (Ciudad c : ciudades) {
            suma += c.getTemperaturaMedia();
            maxima = Math.max(maxima, c.getTemperaturaMedia());
            minima = Math.min(minima, c.getTemperaturaMedia());
        }
        double media = suma / ciudades.size();

        try (PrintWriter pw = new PrintWriter(
                new FileWriter("informe_temperaturas.txt", StandardCharsets.UTF_8))) {

            pw.println("Informe de temperaturas medias anuales");
            pw.println("=======================================");
            pw.println();
            // Se usa Locale.US explícitamente (punto decimal) en vez de
            // depender del Locale del sistema, siguiendo la recomendación
            // del Apartado "El separador decimal y el Locale" del capítulo.
            pw.printf(Locale.US, "%-15s %10s%n", "Ciudad", "Temp. (°C)");
            pw.printf(Locale.US, "%-15s %10s%n", "-".repeat(15), "-".repeat(10));
            for (Ciudad c : ciudades) {
                pw.printf(Locale.US, "%-15s %10.2f%n", c.getNombre(), c.getTemperaturaMedia());
            }
            pw.println();
            pw.printf(Locale.US, "Temperatura media: %.2f °C%n", media);
            pw.printf(Locale.US, "Temperatura máxima: %.2f °C%n", maxima);
            pw.printf(Locale.US, "Temperatura mínima: %.2f °C%n", minima);

        } catch (IOException e) {
            System.out.println("Error al escribir el informe: " + e.getMessage());
            return;
        }

        System.out.println("Informe generado en informe_temperaturas.txt");
    }
}
