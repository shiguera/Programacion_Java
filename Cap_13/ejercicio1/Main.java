public class Main {
    public static void main(String[] args) {
        Pila<String> pilaTexto = new Pila<>(3);
        System.out.println("¿Vacía? " + pilaTexto.estaVacia()); // true
        pilaTexto.apilar("uno");
        pilaTexto.apilar("dos");
        pilaTexto.apilar("tres");
        System.out.println("¿Llena? " + pilaTexto.estaLlena()); // true
        System.out.println("Tope: " + pilaTexto.tope());        // tres
        System.out.println("Desapilado: " + pilaTexto.desapilar()); // tres
        System.out.println("Desapilado: " + pilaTexto.desapilar()); // dos
        System.out.println("¿Llena? " + pilaTexto.estaLlena()); // false

        Pila<Integer> pilaEnteros = new Pila<>(5);
        pilaEnteros.apilar(10);
        pilaEnteros.apilar(20);
        pilaEnteros.apilar(30);
        System.out.println("Tope: " + pilaEnteros.tope()); // 30
        while (!pilaEnteros.estaVacia()) {
            System.out.println("Desapilado: " + pilaEnteros.desapilar());
        }

        try {
            pilaEnteros.desapilar(); // pila ya vacía
        } catch (IllegalStateException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
    }
}
