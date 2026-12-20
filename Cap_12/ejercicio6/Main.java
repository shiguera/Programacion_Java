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

        // Se genera un fichero de origen de prueba para que el ejercicio
        // sea autocontenido y no dependa de ningún fichero externo.
        try (PrintWriter pw = new PrintWriter(new FileWriter(origen, StandardCharsets.UTF_8))) {
            pw.println("Primera línea de prueba");
            pw.println("Segunda línea, con acentos: áéíóú, ñ");
            pw.println("Tercera y última línea");
        } catch (IOException e) {
            System.out.println("Error al crear el fichero de origen: " + e.getMessage());
            return;
        }

        try {
            CopiadorFicheros.copiarFichero(origen, destino);
            System.out.println("Fichero copiado de " + origen + " a " + destino);
        } catch (IOException e) {
            System.out.println("Error al copiar el fichero: " + e.getMessage());
            return;
        }

        try {
            List<String> lineasOrigen = Files.readAllLines(Path.of(origen));
            List<String> lineasDestino = Files.readAllLines(Path.of(destino));
            boolean iguales = lineasOrigen.equals(lineasDestino);
            System.out.println("¿Contenido idéntico? " + iguales);
        } catch (IOException e) {
            System.out.println("Error al verificar la copia: " + e.getMessage());
        }
    }
}
