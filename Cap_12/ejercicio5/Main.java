import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        // El tercer argumento "true" del constructor de FileWriter abre el
        // fichero en modo append: añade al final sin borrar lo anterior.
        // PrintWriter no ofrece un constructor con ese argumento, así que
        // hay que envolver un FileWriter ya abierto en ese modo (ver la
        // Nota "Modo de apertura" del capítulo).
        try (PrintWriter pw = new PrintWriter(
                new FileWriter("registro.log", StandardCharsets.UTF_8, true))) {
            pw.println("[" + LocalDateTime.now() + "] Programa iniciado");
        } catch (IOException e) {
            System.out.println("Error al escribir el log: " + e.getMessage());
        }

        System.out.println("Entrada añadida a registro.log. Ejecuta el programa "
                + "varias veces para ver cómo se acumulan las entradas.");
    }
}
