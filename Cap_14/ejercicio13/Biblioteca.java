import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Biblioteca {
    private Set<Libro> catalogo = new HashSet<>();
    private Map<Integer, Socio> socios = new HashMap<>();
    private Map<String, Integer> prestamos = new HashMap<>(); // isbn -> id del socio

    public void registrarSocio(Socio socio) {
        if (socios.containsKey(socio.id())) {
            throw new IllegalArgumentException("Ya existe un socio con id " + socio.id());
        }
        socios.put(socio.id(), socio);
    }

    public void añadirLibro(Libro libro) {
        // Se comprueba por ISBN, no con equals() del record completo, ya
        // que dos ejemplares con el mismo ISBN siempre deben ser el mismo
        // libro, aunque alguien los introdujera con datos ligeramente
        // distintos por error.
        if (buscarPorIsbn(libro.isbn()) != null) {
            throw new IllegalArgumentException("Ya existe un libro con ISBN " + libro.isbn());
        }
        catalogo.add(libro);
    }

    public void prestar(String isbn, int idSocio) {
        Libro libro = buscarPorIsbn(isbn);
        if (libro == null) {
            throw new IllegalArgumentException("No existe ningún libro con ISBN " + isbn);
        }
        if (prestamos.containsKey(isbn)) {
            throw new IllegalStateException("El libro con ISBN " + isbn + " ya está prestado");
        }
        if (!socios.containsKey(idSocio)) {
            throw new IllegalArgumentException("No existe ningún socio con id " + idSocio);
        }
        prestamos.put(isbn, idSocio);
    }

    public void devolver(String isbn) {
        if (!prestamos.containsKey(isbn)) {
            throw new IllegalStateException("El libro con ISBN " + isbn + " no estaba prestado");
        }
        prestamos.remove(isbn);
    }

    public List<Libro> listarPrestamosPorSocio(int idSocio) {
        if (!socios.containsKey(idSocio)) {
            throw new IllegalArgumentException("No existe ningún socio con id " + idSocio);
        }
        List<Libro> resultado = new ArrayList<>();
        for (Map.Entry<String, Integer> prestamo : prestamos.entrySet()) {
            if (prestamo.getValue() == idSocio) {
                resultado.add(buscarPorIsbn(prestamo.getKey()));
            }
        }
        return resultado;
    }

    private Libro buscarPorIsbn(String isbn) {
        for (Libro libro : catalogo) {
            if (libro.isbn().equals(isbn)) {
                return libro;
            }
        }
        return null;
    }
}
