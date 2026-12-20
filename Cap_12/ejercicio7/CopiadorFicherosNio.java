import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CopiadorFicherosNio {

    public static void copiarFichero(String origen, String destino) throws IOException {
        List<String> lineas = Files.readAllLines(Path.of(origen));
        Files.write(Path.of(destino), lineas);
    }
}
