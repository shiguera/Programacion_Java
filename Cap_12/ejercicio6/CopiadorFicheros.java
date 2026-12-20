import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class CopiadorFicheros {

    public static void copiarFichero(String origen, String destino) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(origen, StandardCharsets.UTF_8));
             PrintWriter pw = new PrintWriter(new FileWriter(destino, StandardCharsets.UTF_8))) {

            String linea;
            while ((linea = br.readLine()) != null) {
                pw.println(linea);
            }
        }
    }
}
