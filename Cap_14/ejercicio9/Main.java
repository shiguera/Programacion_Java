import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) {
        PriorityQueue<Tarea> tareas = new PriorityQueue<>();

        tareas.offer(new Tarea("Responder correo", 2));
        tareas.offer(new Tarea("Corregir bug en producción", 5));
        tareas.offer(new Tarea("Actualizar documentación", 1));
        tareas.offer(new Tarea("Preparar presentación", 3));
        tareas.offer(new Tarea("Revisar pull request", 4));

        System.out.println("Procesando tareas en orden de prioridad decreciente:");
        while (!tareas.isEmpty()) {
            System.out.println("  " + tareas.poll());
        }
    }
}
