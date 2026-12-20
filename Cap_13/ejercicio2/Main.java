public class Main {
    public static void main(String[] args) {
        Entrada<String, Integer> edad = new Entrada<>("edad", 30);
        System.out.println(edad); // edad -> 30

        Entrada<String, String> capital = new Entrada<>("España", "Madrid");
        System.out.println(capital); // España -> Madrid

        Entrada<Integer, Boolean> esPrimo = new Entrada<>(7, true);
        System.out.println(esPrimo); // 7 -> true

        edad.setValor(31);
        System.out.println(edad); // edad -> 31
    }
}
