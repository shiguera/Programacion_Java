import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Catalogo {
    private List<Producto> productos = new ArrayList<>();

    public void añadir(Producto producto) {
        productos.add(producto);
    }

    // Vista no modificable: conectada a la lista interna. Si "productos"
    // cambia después, el cambio se ve a través de esta vista.
    public List<Producto> getProductos() {
        return Collections.unmodifiableList(productos);
    }

    // Colección verdaderamente inmutable: copia independiente de
    // "productos" en el momento de la llamada. Cambios posteriores en
    // "productos" NO se reflejan aquí.
    public List<Producto> getCatalogoCopia() {
        return List.copyOf(productos);
    }
}
