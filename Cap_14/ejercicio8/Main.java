import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Queue<String> colaImpresion = new ArrayDeque<>();
        Scanner teclado = new Scanner(System.in);

        boolean salir = false;
        while (!salir) {
            System.out.println();
            System.out.println("1. Añadir documento");
            System.out.println("2. Procesar siguiente documento");
            System.out.println("3. Consultar siguiente documento");
            System.out.println("4. Mostrar documentos pendientes");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            int opcion = Integer.parseInt(teclado.nextLine().trim());

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre del documento: ");
                    String documento = teclado.nextLine();
                    colaImpresion.offer(documento);
                    System.out.println("Añadido a la cola: " + documento);
                }
                case 2 -> {
                    String procesado = colaImpresion.poll();
                    if (procesado == null) {
                        System.out.println("No hay documentos pendientes.");
                    } else {
                        System.out.println("Procesando: " + procesado);
                    }
                }
                case 3 -> {
                    String siguiente = colaImpresion.peek();
                    if (siguiente == null) {
                        System.out.println("No hay documentos pendientes.");
                    } else {
                        System.out.println("Siguiente a imprimir: " + siguiente);
                    }
                }
                case 4 -> System.out.println("Pendientes: " + colaImpresion);
                case 5 -> salir = true;
                default -> System.out.println("Opción no válida.");
            }
        }
        System.out.println("Fin del programa.");
    }
}
