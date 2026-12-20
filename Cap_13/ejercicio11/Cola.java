public class Cola<T> {
    private final Object[] elementos; // no se puede crear un array T[]
    private int frente;    // índice del elemento más antiguo
    private int cantidad;  // número de elementos actualmente en la cola

    public Cola(int capacidad) {
        elementos = new Object[capacidad];
        frente = 0;
        cantidad = 0;
    }

    public void encolar(T elemento) {
        if (estaLlena()) {
            throw new IllegalStateException("La cola está llena");
        }
        int posicionInsercion = (frente + cantidad) % elementos.length;
        elementos[posicionInsercion] = elemento;
        cantidad++;
    }

    @SuppressWarnings("unchecked")
    public T desencolar() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola está vacía");
        }
        T elemento = (T) elementos[frente];
        elementos[frente] = null; // evita referencias colgantes
        frente = (frente + 1) % elementos.length;
        cantidad--;
        return elemento;
    }

    @SuppressWarnings("unchecked")
    public T frente() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola está vacía");
        }
        return (T) elementos[frente];
    }

    public boolean estaVacia() {
        return cantidad == 0;
    }

    public boolean estaLlena() {
        return cantidad == elementos.length;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < cantidad; i++) {
            sb.append(elementos[(frente + i) % elementos.length]);
            if (i < cantidad - 1) {
                sb.append(", ");
            }
        }
        return sb.append("]").toString();
    }
}
