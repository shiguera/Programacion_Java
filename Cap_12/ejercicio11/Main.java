import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String fichero = "enteros.bin";
        int cantidad = 10;

        int[] escritos = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            escritos[i] = (int) (Math.random() * 100) + 1; // entre 1 y 100
        }

        // Escritura: primero el número de valores, después los valores.
        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(new FileOutputStream(fichero)))) {
            dos.writeInt(cantidad);
            for (int valor : escritos) {
                dos.writeInt(valor);
            }
        } catch (IOException e) {
            System.out.println("Error al escribir: " + e.getMessage());
            return;
        }

        // Lectura: primero el número de valores, luego exactamente esa
        // cantidad de enteros.
        int[] leidos;
        try (DataInputStream dis = new DataInputStream(
                new BufferedInputStream(new FileInputStream(fichero)))) {
            int numeroLeido = dis.readInt();
            leidos = new int[numeroLeido];
            for (int i = 0; i < numeroLeido; i++) {
                leidos[i] = dis.readInt();
            }
        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
            return;
        }

        System.out.println("Array escrito: " + Arrays.toString(escritos));
        System.out.println("Array leído:   " + Arrays.toString(leidos));
        System.out.println("¿Son idénticos? " + Arrays.equals(escritos, leidos));

        // Tamaño esperado: 4 bytes para el contador (un int) + 4 bytes por
        // cada uno de los 10 enteros = 4 + 10*4 = 44 bytes.
        long tamanoEsperado = 4L + (long) cantidad * 4L;
        long tamanoReal = new java.io.File(fichero).length();
        System.out.println("Tamaño esperado: " + tamanoEsperado + " bytes");
        System.out.println("Tamaño real: " + tamanoReal + " bytes");
        System.out.println("¿Coincide? " + (tamanoEsperado == tamanoReal));
    }
}
