import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Path directorio = Path.of("prueba");

        try {
            // Crear el directorio si no existe.
            if (!Files.exists(directorio)) {
                Files.createDirectory(directorio);
                System.out.println("Directorio creado: " + directorio);
            }

            // Crear tres ficheros de texto con contenido arbitrario.
            Files.writeString(directorio.resolve("a.txt"), "Contenido del fichero A", StandardCharsets.UTF_8);
            Files.writeString(directorio.resolve("b.txt"), "Contenido del fichero B", StandardCharsets.UTF_8);
            Files.writeString(directorio.resolve("c.txt"), "Contenido del fichero C", StandardCharsets.UTF_8);
            System.out.println("Ficheros a.txt, b.txt y c.txt creados.");

            // Listar el contenido del directorio.
            System.out.println("Contenido de " + directorio + ":");
            try (var contenidos = Files.list(directorio)) {
                List<Path> lista = contenidos.sorted().toList();
                for (Path p : lista) {
                    System.out.println("  " + p.getFileName());
                }
            }

            // Copiar a.txt como a_copia.txt en el mismo directorio.
            Files.copy(directorio.resolve("a.txt"), directorio.resolve("a_copia.txt"),
                    StandardCopyOption.REPLACE_EXISTING);
            System.out.println("a.txt copiado como a_copia.txt");

            // Eliminar b.txt.
            Files.delete(directorio.resolve("b.txt"));
            System.out.println("b.txt eliminado.");

            // Listado final para comprobar el resultado.
            System.out.println("Contenido final de " + directorio + ":");
            try (var contenidos = Files.list(directorio)) {
                List<Path> lista = contenidos.sorted().toList();
                for (Path p : lista) {
                    System.out.println("  " + p.getFileName());
                }
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
