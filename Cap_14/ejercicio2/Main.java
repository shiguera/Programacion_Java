import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        List<Integer> lista = new ArrayList<>(List.of(5, 3, 8, 3, 1, 5, 9, 1));
        System.out.println("Antes: " + lista);

        // Recorriendo en sentido inverso, el primer elemento de cada valor
        // que encontramos es, precisamente, su ÚLTIMA aparición en la
        // lista original. Guardamos los valores ya vistos; si un valor
        // vuelve a aparecer (yendo hacia atrás), es una aparición anterior
        // y por tanto un duplicado que hay que eliminar.
        Set<Integer> vistos = new HashSet<>();
        ListIterator<Integer> iter = lista.listIterator(lista.size());
        while (iter.hasPrevious()) {
            int elemento = iter.previous();
            if (!vistos.add(elemento)) {
                iter.remove();
            }
        }

        System.out.println("Después: " + lista);
    }
}
