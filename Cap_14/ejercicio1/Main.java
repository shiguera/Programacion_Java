import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        List<String> palabras = new ArrayList<>();

        System.out.println("Introduce palabras (escribe \"fin\" para terminar):");
        String palabra = teclado.nextLine();
        while (!palabra.equals("fin")) {
            palabras.add(palabra);
            palabra = teclado.nextLine();
        }

        Set<String> distintas = new HashSet<>(palabras);

        System.out.println("Palabras introducidas: " + palabras.size());
        System.out.println("Palabras distintas: " + distintas.size());

        List<String> ordenadas = new ArrayList<>(palabras);
        Collections.sort(ordenadas);
        System.out.println("Palabras en orden alfabético: " + ordenadas);
    }
}
