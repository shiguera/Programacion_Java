import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String[] palabras = {"uno", "dos", "tres"};
        System.out.println("Primero: " + Algoritmos.primero(palabras));
        System.out.println("Último: " + Algoritmos.ultimo(palabras));
        Algoritmos.invertir(palabras);
        System.out.println("Invertido: " + Arrays.toString(palabras));

        Integer[] numeros = {10, 20, 30, 40};
        System.out.println("Primero: " + Algoritmos.primero(numeros));
        System.out.println("Último: " + Algoritmos.ultimo(numeros));
        Algoritmos.invertir(numeros);
        System.out.println("Invertido: " + Arrays.toString(numeros));

        Double[] decimales = {1.1, 2.2, 3.3};
        System.out.println("Primero: " + Algoritmos.primero(decimales));
        System.out.println("Último: " + Algoritmos.ultimo(decimales));
        Algoritmos.invertir(decimales);
        System.out.println("Invertido: " + Arrays.toString(decimales));
    }
}
