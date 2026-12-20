import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        Function<Integer, Integer> f = x -> x * x;
        Function<Integer, Integer> g = x -> x + 10;
        Function<Integer, String> h = x -> "Resultado: " + x;

        // Primero f, luego g, luego h
        Function<Integer, String> cadena1 = f.andThen(g).andThen(h);

        // Primero g, luego f
        Function<Integer, Integer> cadena2 = g.andThen(f);

        for (int valor : new int[] {2, 3, 5}) {
            System.out.println("valor = " + valor);
            System.out.println("  f.andThen(g).andThen(h): " + cadena1.apply(valor));
            System.out.println("  g.andThen(f): " + cadena2.apply(valor));
        }

        // Comprobación manual para valor = 3:
        // cadena1: f(3)=9, g(9)=19, h(19)="Resultado: 19"
        // cadena2: g(3)=13, f(13)=169
    }
}
