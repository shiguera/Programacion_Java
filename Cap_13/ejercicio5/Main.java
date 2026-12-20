public class Main {

    // El método solo llama a getCantidad() y getElemento(), que no
    // dependen del tipo concreto T: no hace falta conocerlo, así que el
    // comodín sin acotar (?) es la opción adecuada, en vez de declarar un
    // parámetro de tipo propio para el método.
    public static void imprimirPila(Pila<?> pila) {
        System.out.print("[");
        for (int i = pila.getCantidad() - 1; i >= 0; i--) {
            System.out.print(pila.getElemento(i));
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println("] (tope primero)");
    }

    public static void main(String[] args) {
        Pila<String> pilaTexto = new Pila<>(5);
        pilaTexto.apilar("uno");
        pilaTexto.apilar("dos");
        pilaTexto.apilar("tres");
        imprimirPila(pilaTexto);
        System.out.println("¿Sigue llena de 3 elementos? " + (pilaTexto.getCantidad() == 3));

        Pila<Integer> pilaEnteros = new Pila<>(5);
        pilaEnteros.apilar(10);
        pilaEnteros.apilar(20);
        imprimirPila(pilaEnteros);
    }
}
