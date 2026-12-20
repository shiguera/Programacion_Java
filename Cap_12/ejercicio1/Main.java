import java.io.File;
import java.util.Arrays;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        File directorioActual = new File(".");

        File[] contenidos = directorioActual.listFiles();
        if (contenidos == null) {
            System.out.println("No es un directorio o no es accesible.");
            return;
        }

        // Directorios primero, luego ficheros; cada grupo en orden
        // alfabético. Comparator.comparing(File::isDirectory) ordenaría
        // false antes que true (ficheros antes que directorios), así que
        // se invierte con reversed() para que los directorios vayan primero.
        Arrays.sort(contenidos, Comparator
                .comparing(File::isDirectory).reversed()
                .thenComparing(File::getName));

        for (File f : contenidos) {
            String tipo = f.isDirectory() ? "[DIR]  " : "[FICH] ";
            System.out.println(tipo + f.getName() + " (" + f.length() + " bytes)");
        }
    }
}
