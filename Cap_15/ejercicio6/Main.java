import java.util.List;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        List<Integer> numeros = IntStream.rangeClosed(1, 10).boxed().toList();

        boolean todosPositivos = numeros.stream().allMatch(n -> n > 0);
        System.out.println("¿Todos positivos? " + todosPositivos); // true

        boolean algunoDivisible7 = numeros.stream().anyMatch(n -> n % 7 == 0);
        System.out.println("¿Alguno divisible por 7? " + algunoDivisible7); // true (7)

        int producto = numeros.stream().reduce(1, (a, b) -> a * b);
        System.out.println("Producto de todos: " + producto); // 3628800 (10!)

        numeros.stream()
                .filter(n -> n % 3 == 0 && n > 4)
                .findFirst()
                .ifPresent(n -> System.out.println("Primer divisible por 3 y mayor que 4: " + n)); // 6

        int sumaCuadradosImpares = numeros.stream()
                .filter(n -> n % 2 != 0)
                .mapToInt(n -> n * n)
                .sum();
        System.out.println("Suma de cuadrados de los impares: " + sumaCuadradosImpares); // 1+9+25+49+81=165
    }
}
