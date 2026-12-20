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

    // --- Demostraciones de borrado de tipos (Ejercicio 13.10) ---

    // 1) No se puede instanciar el parámetro de tipo: en tiempo de
    //    ejecución, por el borrado de tipos, no hay forma de saber qué
    //    tipo concreto representa T, así que "new T()" no compila.
    // public T crearVacio() {
    //     return new T();  // ERROR de compilación
    // }
    //
    //    Alternativa correcta: pasar un "fabricante" del objeto, por
    //    ejemplo un java.util.function.Supplier<T>, que sí sabe crear
    //    instancias porque se define fuera de la clase genérica:
    public T crearVacio(java.util.function.Supplier<T> fabricante) {
        return fabricante.get();
    }

    // 2) Un método estático no puede usar el parámetro de tipo de la
    //    clase (T pertenece a cada instancia, no a la clase en sí):
    // public static Pila<T> crearPilaDeUnElemento(T elemento) { ... } // ERROR
    //
    //    Alternativa correcta: el método estático declara su propio
    //    parámetro de tipo, independiente del de la clase:
    public static <U> Pila<U> crearPilaDeUnElemento(U elemento, int capacidad) {
        Pila<U> pila = new Pila<>(capacidad);
        pila.apilar(elemento);
        return pila;
    }
}
