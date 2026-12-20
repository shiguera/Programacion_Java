public class Algoritmos {

    public static <T> T primero(T[] array) {
        return array[0];
    }

    public static <T> T ultimo(T[] array) {
        return array[array.length - 1];
    }

    public static <T> void invertir(T[] array) {
        int izquierda = 0;
        int derecha = array.length - 1;
        while (izquierda < derecha) {
            T temporal = array[izquierda];
            array[izquierda] = array[derecha];
            array[derecha] = temporal;
            izquierda++;
            derecha--;
        }
    }

    // Límite superior: T debe implementar Comparable<T> para poder
    // invocar compareTo() sobre sus elementos.
    public static <T extends Comparable<T>> T maximo(T[] array) {
        T max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(max) > 0) {
                max = array[i];
            }
        }
        return max;
    }
}
