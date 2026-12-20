public class Main {
    public static void main(String[] args) {
        Transformador<String, String> aMayusculas = new ConvertidorAMayusculas();
        System.out.println(aMayusculas.transformar("hola mundo")); // HOLA MUNDO

        Transformador<String, Integer> aEntero = new ConvertidorAEntero();
        System.out.println(aEntero.transformar("42") + 8); // 50

        Transformador<Integer, Integer> cuadrado = new Cuadrado();
        System.out.println(cuadrado.transformar(6)); // 36
    }
}
