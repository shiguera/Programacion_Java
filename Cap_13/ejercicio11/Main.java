public class Main {
    public static void main(String[] args) {
        Cola<String> cola = new Cola<>(4);
        System.out.println("¿Vacía? " + cola.estaVacia()); // true

        cola.encolar("A");
        System.out.println("Tras encolar A: " + cola);
        cola.encolar("B");
        System.out.println("Tras encolar B: " + cola);
        cola.encolar("C");
        System.out.println("Tras encolar C: " + cola);

        System.out.println("Frente: " + cola.frente()); // A
        System.out.println("Desencolado: " + cola.desencolar()); // A
        System.out.println("Estado: " + cola);

        // Encolar más elementos para forzar el "dar la vuelta" del array circular
        cola.encolar("D");
        System.out.println("Tras encolar D: " + cola);
        cola.encolar("E"); // ocupa la posición que dejó libre "A"
        System.out.println("Tras encolar E: " + cola);
        System.out.println("¿Llena? " + cola.estaLlena()); // true

        while (!cola.estaVacia()) {
            System.out.println("Desencolado: " + cola.desencolar() + " -> queda: " + cola);
        }

        try {
            cola.desencolar(); // cola ya vacía
        } catch (IllegalStateException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
    }
}
