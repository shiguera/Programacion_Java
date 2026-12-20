import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Agenda {
    private final String rutaFichero;
    private final List<Contacto> contactos = new ArrayList<>();

    public Agenda(String rutaFichero) {
        this.rutaFichero = rutaFichero;
    }

    public void cargar() throws IOException {
        contactos.clear();
        if (!Files.exists(Path.of(rutaFichero))) {
            return; // primera ejecución: todavía no existe el fichero
        }
        try (Scanner scanner = new Scanner(new FileReader(rutaFichero, StandardCharsets.UTF_8))) {
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine();
                if (!linea.isBlank()) {
                    contactos.add(Contacto.fromCsv(linea));
                }
            }
        }
    }

    public void guardar() throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(rutaFichero, StandardCharsets.UTF_8))) {
            for (Contacto c : contactos) {
                pw.println(c.toCsv());
            }
        }
    }

    public void anadir(Contacto contacto) {
        contactos.add(contacto);
    }

    public List<Contacto> listarTodos() {
        return contactos;
    }

    public List<Contacto> buscarPorNombre(String nombre) {
        List<Contacto> encontrados = new ArrayList<>();
        for (Contacto c : contactos) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                encontrados.add(c);
            }
        }
        return encontrados;
    }

    public boolean eliminarPorNombre(String nombre) {
        return contactos.removeIf(c -> c.getNombre().equalsIgnoreCase(nombre));
    }
}
