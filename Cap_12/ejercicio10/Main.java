import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Alumno> alumnos = new ArrayList<>();

        try (Scanner scanner = new Scanner(new FileReader("alumnos.txt", StandardCharsets.UTF_8))) {
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine().trim();
                if (linea.isEmpty()) {
                    continue;
                }
                String[] campos = linea.split(";");
                String nombre = campos[0];
                double[] notas = {
                        Double.parseDouble(campos[1]),
                        Double.parseDouble(campos[2]),
                        Double.parseDouble(campos[3])
                };
                alumnos.add(new Alumno(nombre, notas));
            }
        } catch (IOException e) {
            System.out.println("Error al leer alumnos.txt: " + e.getMessage());
            return;
        }

        // Cabecera
        System.out.printf(Locale.US, "%-20s %6s %6s %6s %6s%n",
                "Nombre", "Nota1", "Nota2", "Nota3", "Media");
        System.out.printf(Locale.US, "%-20s %6s %6s %6s %6s%n",
                "-".repeat(20), "-".repeat(6), "-".repeat(6), "-".repeat(6), "-".repeat(6));

        // Filas de cada alumno
        double[] sumasPorNota = new double[3];
        for (Alumno a : alumnos) {
            double[] notas = a.getNotas();
            System.out.printf(Locale.US, "%-20s %6.2f %6.2f %6.2f %6.2f%n",
                    a.getNombre(), notas[0], notas[1], notas[2], a.getMedia());
            for (int i = 0; i < notas.length; i++) {
                sumasPorNota[i] += notas[i];
            }
        }

        // Fila final con la media de cada nota sobre todos los alumnos
        int n = alumnos.size();
        double mediaGeneral = (sumasPorNota[0] + sumasPorNota[1] + sumasPorNota[2]) / (3.0 * n);
        System.out.printf(Locale.US, "%-20s %6.2f %6.2f %6.2f %6.2f%n",
                "MEDIA DE LA CLASE", sumasPorNota[0] / n, sumasPorNota[1] / n,
                sumasPorNota[2] / n, mediaGeneral);
    }
}
