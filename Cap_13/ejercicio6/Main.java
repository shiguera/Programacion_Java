public class Main {

    // ? extends Number: acepta Pila<Integer>, Pila<Double>, etc. El método
    // solo LEE elementos (produce valores que se leen), así que según el
    // principio PECS corresponde "extends", no "super".
    public static double sumarElementos(Pila<? extends Number> pila) {
        double suma = 0.0;
        for (int i = 0; i < pila.getCantidad(); i++) {
            suma += pila.getElemento(i).doubleValue();
        }
        return suma;
    }

    public static void main(String[] args) {
        Pila<Integer> pilaEnteros = new Pila<>(5);
        pilaEnteros.apilar(10);
        pilaEnteros.apilar(20);
        pilaEnteros.apilar(30);
        System.out.println("Suma (enteros): " + sumarElementos(pilaEnteros)); // 60.0

        Pila<Double> pilaDecimales = new Pila<>(5);
        pilaDecimales.apilar(1.5);
        pilaDecimales.apilar(2.5);
        System.out.println("Suma (decimales): " + sumarElementos(pilaDecimales)); // 4.0

        // Pila<String> pilaTexto = new Pila<>(5);
        // sumarElementos(pilaTexto);
        // ERROR de compilación: String no es subtipo de Number, así que
        // Pila<String> no es compatible con Pila<? extends Number>.
    }
}
