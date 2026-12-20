public class Main {

    // ? super Integer: acepta Pila<Integer>, Pila<Number> y Pila<Object>.
    // El método ESCRIBE (apila) valores de tipo Integer, así que según el
    // principio PECS corresponde "super", no "extends".
    public static void rellenarConCeros(Pila<? super Integer> pila, int n) {
        for (int i = 0; i < n; i++) {
            pila.apilar(0);
        }
    }

    public static void main(String[] args) {
        Pila<Integer> pilaEnteros = new Pila<>(5);
        rellenarConCeros(pilaEnteros, 3);
        System.out.println("Pila<Integer> rellenada: " + pilaEnteros.getCantidad() + " elementos");

        Pila<Number> pilaNumeros = new Pila<>(5);
        rellenarConCeros(pilaNumeros, 2);
        System.out.println("Pila<Number> rellenada: " + pilaNumeros.getCantidad() + " elementos");

        Pila<Object> pilaObjetos = new Pila<>(5);
        rellenarConCeros(pilaObjetos, 1);
        System.out.println("Pila<Object> rellenada: " + pilaObjetos.getCantidad() + " elementos");

        // Pila<Double> pilaDecimales = new Pila<>(5);
        // rellenarConCeros(pilaDecimales, 2);
        // ERROR de compilación: Double no es superclase de Integer, así
        // que Pila<Double> no es compatible con Pila<? super Integer>.
    }
}
