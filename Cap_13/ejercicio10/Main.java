import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // 1) Array de tipo genérico parametrizado: NO compila.
        // Pila<String>[] pilas = new Pila<String>[10];
        // ERROR: "generic array creation". En tiempo de ejecución la JVM
        // solo conoce el tipo "raw" Pila, así que no puede garantizar que
        // todos los elementos del array sean realmente Pila<String> (por
        // ejemplo, al insertar en una posición a través de una referencia
        // Object[], cosa que el compilador no puede impedir del todo).
        //
        // Alternativa correcta: usar una colección genérica en vez de un
        // array, que sí admite tipos parametrizados sin restricciones:
        List<Pila<String>> listaDePilas = new ArrayList<>();
        listaDePilas.add(new Pila<>(5));
        System.out.println("Alternativa válida: List<Pila<String>> con "
                + listaDePilas.size() + " elemento(s)");

        // 2) instanceof con un tipo genérico parametrizado: NO compila en
        // el caso general. Si la variable se declara con un tipo más
        // amplio (aquí, Object), el compilador no puede comprobar en
        // tiempo de ejecución el argumento de tipo "String", porque ha
        // desaparecido por el borrado de tipos:
        Pila<String> pilaTexto = new Pila<>(3);
        Object comoObjeto = pilaTexto;
        // if (comoObjeto instanceof Pila<String>) { ... }
        // ERROR: "Object cannot be safely cast to Pila<String>".
        //
        // Nota: si la variable ya está declarada como Pila<String> (su
        // tipo estático coincide exactamente), "pilaTexto instanceof
        // Pila<String>" sí compila, porque el compilador puede
        // resolverlo sin necesidad de comprobar nada en tiempo de
        // ejecución (siempre es true). Pero en el caso general, como
        // con "comoObjeto" arriba, no es posible.
        //
        // Alternativa correcta: comprobar solo el tipo "raw" (sin
        // parámetro), que es lo único que existe en tiempo de ejecución:
        System.out.println("¿Es una Pila? " + (comoObjeto instanceof Pila));

        // 3) Instanciar el parámetro de tipo con "new T()" dentro de
        // Pila<T>: ver los comentarios en Pila.java. Alternativa correcta
        // usando un Supplier<T>:
        String valorCreado = pilaTexto.crearVacio(() -> "valor por defecto");
        System.out.println("Creado con Supplier: " + valorCreado);

        // 4) Usar el parámetro de tipo de la clase en un método estático:
        // ver los comentarios en Pila.java. Alternativa correcta usando
        // un parámetro de tipo propio del método estático (U):
        Pila<Integer> pilaDeUno = Pila.crearPilaDeUnElemento(42, 5);
        System.out.println("Pila creada con método estático genérico: tope = "
                + pilaDeUno.tope());
    }
}
