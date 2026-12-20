public class Entrada<C, V> {
    private C clave;
    private V valor;

    public Entrada(C clave, V valor) {
        this.clave = clave;
        this.valor = valor;
    }

    public C getClave() {
        return clave;
    }

    public V getValor() {
        return valor;
    }

    public void setValor(V valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return clave + " -> " + valor;
    }
}
