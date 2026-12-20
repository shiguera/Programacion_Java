import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String origen = "origen.txt";
        String destino = "destino.txt";

        try (PrintWriter pw = new PrintWriter(new FileWriter(origen, StandardCharsets.UTF_8))) {
            pw.println("Primera línea de prueba");
            pw.println("Segunda línea, con acentos: áéíóú, ñ");
            pw.println("Tercera y última línea");
        } catch (IOException e) {
            System.out.println("Error al crear el fichero de origen: " + e.getMessage());
            return;
        }

        try {
            CopiadorFicherosNio.copiarFichero(origen, destino);
            System.out.println("Fichero copiado de " + origen + " a " + destino);

            List<String> lineasOrigen = Files.readAllLines(Path.of(origen));
            List<String> lineasDestino = Files.readAllLines(Path.of(destino));
            System.out.println("¿Contenido idéntico? " + lineasOrigen.equals(lineasDestino));
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Comparación de la cantidad de código con el Ejercicio 12.6: la
        // versión con java.nio.file es considerablemente más corta porque
        // Files.readAllLines() y Files.write() se encargan de abrir,
        // recorrer y cerrar los flujos internamente; no hace falta
        // declarar explícitamente ningún BufferedReader/PrintWriter ni un
        // try-with-resources propio, a costa de cargar el fichero completo
        // en memoria en lugar de procesarlo línea a línea.
    }
}
