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

        System.out.println("--- Recorrido con entrySet() (recomendado) ---");
        // Con entrySet() obtenemos clave Y valor en cada iteración: no hace
        // falta volver a consultar el mapa con get() para cada clave, así
        // que esta forma evita una búsqueda adicional por departamento.
        for (Map.Entry<String, List<Trabajador>> entrada : porDepartamento.entrySet()) {
            String departamento = entrada.getKey();
            List<Trabajador> lista = entrada.getValue();
            imprimirResumen(departamento, lista);
        }

        System.out.println();
        System.out.println("--- Recorrido con keySet() (menos eficiente) ---");
        // Con keySet() solo tenemos la clave; para obtener la lista de
        // trabajadores hay que llamar a porDepartamento.get(departamento),
        // lo que supone una búsqueda adicional en el mapa por cada
        // departamento recorrido. El resultado es idéntico, pero con un
        // coste extra que entrySet() evita.
        for (String departamento : porDepartamento.keySet()) {
            List<Trabajador> lista = porDepartamento.get(departamento); // búsqueda extra
            imprimirResumen(departamento, lista);
        }
    }

    private static void imprimirResumen(String departamento, List<Trabajador> lista) {
        List<Trabajador> ordenada = new ArrayList<>(lista);
        Collections.sort(ordenada, new ComparadorPorSalarioDescendente());

        double sumaSalarios = 0;
        for (Trabajador t : lista) {
            sumaSalarios += t.salario();
        }
        double media = sumaSalarios / lista.size();
        Trabajador masPagado = ordenada.get(0);

        System.out.println(departamento + ": " + lista.size() + " trabajador(es), "
                + "salario medio = " + media + ", "
                + "mayor salario = " + masPagado.nombre());
    }
}
