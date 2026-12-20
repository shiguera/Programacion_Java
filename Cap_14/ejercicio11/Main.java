import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Punto p1 = new Punto(0, 0);
        Punto p2 = new Punto(1, 1);
        Punto p3 = new Punto(2, 2);

        Segmento s1 = new Segmento(p1, p2);
        Segmento s2 = new Segmento(p2, p3);
        Segmento s3 = new Segmento(p1, p2); // mismos extremos que s1: duplicado
        Segmento s4 = new Segmento(p1, p3);

        Set<Segmento> segmentos = new HashSet<>();
        segmentos.add(s1);
        segmentos.add(s2);
        segmentos.add(s3);
        segmentos.add(s4);

        System.out.println("Tamaño del conjunto: " + segmentos.size()); // 3: s3 no se añade
        System.out.println("Conjunto: " + segmentos);

        Map<Punto, List<Segmento>> porOrigen = new HashMap<>();
        for (Segmento s : List.of(s1, s2, s3, s4)) {
            if (!porOrigen.containsKey(s.origen())) {
                porOrigen.put(s.origen(), new ArrayList<>());
            }
            // Solo añadimos si el segmento no estaba ya (evita duplicados
            // lógicos en las listas, igual que hace el propio Set)
            if (!porOrigen.get(s.origen()).contains(s)) {
                porOrigen.get(s.origen()).add(s);
            }
        }

        System.out.println();
        System.out.println("Segmentos agrupados por punto de origen:");
        for (Map.Entry<Punto, List<Segmento>> entrada : porOrigen.entrySet()) {
            System.out.println("  " + entrada.getKey() + " -> " + entrada.getValue());
        }
    }
}
