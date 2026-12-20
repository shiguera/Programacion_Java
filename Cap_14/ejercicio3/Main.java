import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Integer> a = new HashSet<>(Set.of(1, 2, 3, 4, 5));
        Set<Integer> b = new HashSet<>(Set.of(4, 5, 6, 7));

        System.out.println("A = " + a);
        System.out.println("B = " + b);

        // Se opera siempre sobre copias, para no modificar A ni B.
        Set<Integer> union = new HashSet<>(a);
        union.addAll(b);
        System.out.println("A ∪ B = " + union);

        Set<Integer> interseccion = new HashSet<>(a);
        interseccion.retainAll(b);
        System.out.println("A ∩ B = " + interseccion);

        Set<Integer> diferenciaAB = new HashSet<>(a);
        diferenciaAB.removeAll(b);
        System.out.println("A \\ B = " + diferenciaAB);

        Set<Integer> diferenciaBA = new HashSet<>(b);
        diferenciaBA.removeAll(a);
        System.out.println("B \\ A = " + diferenciaBA);

        Set<Integer> subconjunto = Set.of(1, 2);
        System.out.println("¿{1, 2} es subconjunto de A? " + a.containsAll(subconjunto)); // true
        System.out.println("¿A es subconjunto de B? " + b.containsAll(a)); // false

        // A y B no han cambiado, al haber operado siempre sobre copias:
        System.out.println("A sigue siendo: " + a);
        System.out.println("B sigue siendo: " + b);
    }
}
