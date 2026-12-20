import java.util.List;

public class Main {
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();
        catalogo.añadir(new Producto("Teclado", 29.90));
        catalogo.añadir(new Producto("Ratón", 14.50));

        List<Producto> vista = catalogo.getProductos();
        List<Producto> copia = catalogo.getCatalogoCopia();

        System.out.println("Vista inicial: " + vista);
        System.out.println("Copia inicial: " + copia);

        // Ninguna de las dos puede modificarse directamente:
        try {
            vista.add(new Producto("Monitor", 199.0));
        } catch (UnsupportedOperationException e) {
            System.out.println("vista.add() lanza UnsupportedOperationException, como se esperaba");
        }
        try {
            copia.add(new Producto("Monitor", 199.0));
        } catch (UnsupportedOperationException e) {
            System.out.println("copia.add() lanza UnsupportedOperationException, como se esperaba");
        }

        // Ahora se añade un producto a través del propio catálogo (es
        // decir, a la lista mutable interna):
        catalogo.añadir(new Producto("Monitor", 199.0));

        // La vista está conectada a la lista interna: refleja el cambio.
        System.out.println("Vista tras añadir en el catálogo: " + vista); // 3 elementos

        // La copia se tomó ANTES de ese cambio y es independiente de la
        // lista interna: no lo refleja.
        System.out.println("Copia tras añadir en el catálogo: " + copia); // sigue con 2 elementos
    }
}
