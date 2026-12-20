import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Ciudad> ciudades = new ArrayList<>();

        // Se usa Scanner con nextLine() + split(";") en vez de next()/
        // nextDouble(): los campos están separados por ";", no por
        // espacios, así que next() no es el método adecuado para
        // tokenizarlos. Además, el fichero usa el punto como separador
        // decimal ("15.2"), así que Double.parseDouble() (que siempre
        // espera el punto, sea cual sea el Locale) es más directo aquí
        // que nextDouble(), que dependería del Locale del sistema.
        try (Scanner scanner = new Scanner(
                new FileReader("temperaturas.txt", StandardCharsets.UTF_8))) {

            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine().trim();
                if (linea.isEmpty()) {
                    continue;
                }
                String[] campos = linea.split(";");
                String nombre = campos[0];
                double temperatura = Double.parseDouble(campos[1]);
                ciudades.add(new Ciudad(nombre, temperatura));
            }
        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
            return;
        }

        if (ciudades.isEmpty()) {
            System.out.println("No se ha leído ninguna ciudad.");
            return;
        }

        Ciudad masCalida = ciudades.get(0);
        Ciudad masFria = ciudades.get(0);
        double suma = 0.0;

        for (Ciudad c : ciudades) {
            if (c.getTemperaturaMedia() > masCalida.getTemperaturaMedia()) {
                masCalida = c;
            }
            if (c.getTemperaturaMedia() < masFria.getTemperaturaMedia()) {
                masFria = c;
            }
            suma += c.getTemperaturaMedia();
        }

        double media = suma / ciudades.size();

        System.out.println("Ciudad más cálida: " + masCalida.getNombre()
                + " (" + masCalida.getTemperaturaMedia() + " °C)");
        System.out.println("Ciudad más fría: " + masFria.getNombre()
                + " (" + masFria.getTemperaturaMedia() + " °C)");
        System.out.printf("Temperatura media de todas las ciudades: %.2f °C%n", media);
    }
}
