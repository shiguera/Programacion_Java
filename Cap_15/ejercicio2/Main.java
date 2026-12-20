import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<String> palabras = List.of("sol", "mariposa", "luz", "elefante", "río", "biblioteca");

        List<String> resultado = palabras.stream()
                .map(String::toUpperCase)   // (1) referencia a método de instancia sin objeto, sobre la clase:
                                             //     el propio argumento de la lambda sería el receptor de toUpperCase()
                .filter(s -> s.length() > 4) // lambda: no hay un método que compare la longitud con una constante
                .collect(Collectors.toList());

        resultado.forEach(System.out::println); // (2) referencia a método de instancia sobre un objeto ya creado:
                                                  //     "System.out" ya existe antes de crear la referencia

        System.out.println("Lista resultado: " + resultado);
    }
}
