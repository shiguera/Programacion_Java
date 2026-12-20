import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Intervalo[] intervalos = {
            new Intervalo(0, 5),
            new Intervalo(2, 3),
            new Intervalo(-1, 10),
            new Intervalo(4, 6)
        };

        Arrays.sort(intervalos); // usa el orden natural: compareTo() por longitud
        System.out.println("Intervalos ordenados por longitud:");
        for (Intervalo i : intervalos) {
            System.out.println("  " + i);
        }

        Intervalo mayor = Algoritmos.maximo(intervalos);
        System.out.println("Intervalo de mayor longitud: " + mayor);
    }
}
