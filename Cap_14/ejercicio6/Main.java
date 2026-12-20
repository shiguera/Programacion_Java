import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        List<Trabajador> trabajadores = List.of(
            new Trabajador("Ana", "Ventas", 28000),
            new Trabajador("Luis", "Ventas", 31000),
            new Trabajador("Eva", "Ventas", 26500),
            new Trabajador("Carlos", "Desarrollo", 42000),
            new Trabajador("David", "Desarrollo", 39500),
            new Trabajador("Marta", "Desarrollo", 45000),
            new Trabajador("Pedro", "Desarrollo", 41000),
            new Trabajador("Sara", "Recursos Humanos", 33000),
            new Trabajador("Juan", "Recursos Humanos", 30500),
            new Trabajador("Elena", "Recursos Humanos", 35000),
            new Trabajador("Pablo", "Ventas", 29500)
        );

        Map<String, List<Trabajador>> porDepartamento = new HashMap<>();
        for (Trabajador t : trabajadores) {
            if (!porDepartamento.containsKey(t.departamento())) {
                porDepartamento.put(t.departamento(), new ArrayList<>());
            }
            porDepartamento.get(t.departamento()).add(t);
        }

        for (Map.Entry<String, List<Trabajador>> entrada : porDepartamento.entrySet()) {
            List<Trabajador> lista = entrada.getValue();
            Collections.sort(lista, new ComparadorPorSalarioDescendente());

            System.out.println(entrada.getKey() + ":");
            for (Trabajador t : lista) {
                System.out.println("  " + t.nombre() + " - " + t.salario());
            }
        }
    }
}
