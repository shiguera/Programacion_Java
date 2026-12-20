public class Cache<K, V> {
    // elementos[0] es siempre la entrada más antigua (próxima en ser
    // desalojada); las nuevas entradas se añaden al final.
    private final Entrada<K, V>[] elementos;
    private int cantidad;

    @SuppressWarnings("unchecked")
    public Cache(int capacidad) {
        elementos = new Entrada[capacidad]; // no se puede crear Entrada<K,V>[]
        cantidad = 0;
    }

    public void guardar(K clave, V valor) {
        int indice = buscarIndice(clave);
        if (indice != -1) {
            // La clave ya existe: se actualiza el valor sin cambiar su
            // posición ni contar como una entrada nueva.
            elementos[indice].setValor(valor);
            return;
        }
        if (cantidad == elementos.length) {
            // Caché llena: se desaloja la entrada más antigua (política FIFO)
            eliminarPosicion(0);
        }
        elementos[cantidad++] = new Entrada<>(clave, valor);
    }

    public V obtener(K clave) {
        int indice = buscarIndice(clave);
        return (indice == -1) ? null : elementos[indice].getValor();
    }

    public boolean contiene(K clave) {
        return buscarIndice(clave) != -1;
    }

    public boolean eliminar(K clave) {
        int indice = buscarIndice(clave);
        if (indice == -1) {
            return false;
        }
        eliminarPosicion(indice);
        return true;
    }

    public int tamaño() {
        return cantidad;
    }

    private int buscarIndice(K clave) {
        for (int i = 0; i < cantidad; i++) {
            if (elementos[i].getClave().equals(clave)) {
                return i;
            }
        }
        return -1;
    }

    private void eliminarPosicion(int indice) {
        for (int i = indice; i < cantidad - 1; i++) {
            elementos[i] = elementos[i + 1];
        }
        elementos[cantidad - 1] = null;
        cantidad--;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < cantidad; i++) {
            sb.append(elementos[i]);
            if (i < cantidad - 1) {
                sb.append(", ");
            }
        }
        return sb.append("}").toString();
    }
}
