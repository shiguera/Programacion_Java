import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Producto> productos = new HashSet<>();

        Producto p1 = new Producto("A001", "Teclado");
        Producto p2 = new Producto("A001", "Teclado mecánico"); // mismo código, distinto nombre

        System.out.println("¿Añadido p1? " + productos.add(p1)); // true
        System.out.println("¿Añadido p2? " + productos.add(p2)); // false: mismo código

        System.out.println("Tamaño del conjunto: " + productos.size()); // 1
        System.out.println("Contenido: " + productos); // [A001 - Teclado]

        Producto p3 = new Producto("A002", "Ratón");
        productos.add(p3);
        System.out.println("Tamaño tras añadir A002: " + productos.size()); // 2
    }
}
