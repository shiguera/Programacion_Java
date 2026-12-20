import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        List<String> entradas = List.of("12", "abc", "-7", "3.5", "100", "");

        procesarEnteros(entradas);
    }

    private static void procesarEnteros(List<String> cadenas) {
        Predicate<String> esEnteroValido = s -> s.matches("-?\\d+");
        Function<String, Integer> convertir = Integer::parseInt;
        Consumer<Integer> imprimirCuadrado = n -> System.out.println(n + " -> " + (n * n));

        cadenas.stream()
                .filter(esEnteroValido)
                .map(convertir)
                .forEach(imprimirCuadrado);
    }
}
