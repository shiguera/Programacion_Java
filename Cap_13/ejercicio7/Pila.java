public class Pila<T> {
    private final Object[] elementos; // no se puede crear un array T[] (borrado de tipos)
    private int cantidad;

    public Pila(int capacidad) {
        elementos = new Object[capacidad];
        cantidad = 0;
    }

    public void apilar(T elemento) {
        if (estaLlena()) {
            throw new IllegalStateException("La pila está llena");
        }
        elementos[cantidad++] = elemento;
    }

    @SuppressWarnings("unchecked")
    public T desapilar() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía");
        }
        T elemento = (T) elementos[cantidad - 1];
        elementos[--cantidad] = null; // evita referencias colgantes
        return elemento;
    }

    @SuppressWarnings("unchecked")
    public T tope() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía");
        }
        return (T) elementos[cantidad - 1];
    }

    public boolean estaVacia() {
        return cantidad == 0;
    }

    public boolean estaLlena() {
        return cantidad == elementos.length;
    }

    // Añadido en este ejercicio: expone el contenido para poder imprimirlo
    // sin desapilar nada. El resto de métodos de Pila<T> son idénticos a
    // los del Ejercicio 13.1.
    public int getCantidad() {
        return cantidad;
    }

    @SuppressWarnings("unchecked")
    public T getElemento(int indice) {
        return (T) elementos[indice];
    }
}
