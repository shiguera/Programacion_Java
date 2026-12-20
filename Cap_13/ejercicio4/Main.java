public class Main {
    public static void main(String[] args) {
        Integer[] numeros = {3, 7, 2, 9, 4};
        System.out.println("Máximo: " + Algoritmos.maximo(numeros)); // 9

        Double[] temperaturas = {21.5, 19.8, 23.1, 18.4};
        System.out.println("Máximo: " + Algoritmos.maximo(temperaturas)); // 23.1

        String[] palabras = {"pera", "manzana", "uva", "kiwi"};
        System.out.println("Máximo: " + Algoritmos.maximo(palabras)); // uva (orden alfabético)
    }
}
