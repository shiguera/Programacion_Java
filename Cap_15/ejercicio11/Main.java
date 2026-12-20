import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numeros = List.of(5, 3, 8, 1, 4, 9, 2, 6, 7);

        numeros.stream()
                .filter(n -> n % 2 == 0)
                .peek(n -> System.out.println("Tras filter: " + n))
                .map(n -> n * n)
                .peek(n -> System.out.println("Tras map: " + n))
                .sorted((a, b) -> b - a)
                .forEach(System.out::println);
    }
}
