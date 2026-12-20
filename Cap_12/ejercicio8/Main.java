import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce la palabra a buscar: ");
        String palabra = teclado.nextLine();

        try {
            BuscadorPalabras.Resultado resultado =
                    BuscadorPalabras.buscar("quijote_fragmento.txt", palabra);

            System.out.println("La palabra \"" + palabra + "\" aparece en "
                    + resultado.lineasConCoincidencia + " línea(s) distinta(s), "
                    + resultado.totalApariciones + " vez/veces en total.");
        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
        }

        teclado.close();
    }
}
