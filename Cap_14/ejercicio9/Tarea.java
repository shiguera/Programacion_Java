public record Tarea(String descripcion, int prioridad) implements Comparable<Tarea> {

    // PriorityQueue extrae siempre el elemento "menor" según compareTo().
    // Como queremos que las tareas de MAYOR prioridad salgan primero,
    // invertimos el orden natural de los enteros: una tarea con prioridad
    // más alta debe compararse como "menor" que una de prioridad más baja.
    @Override
    public int compareTo(Tarea otra) {
        return Integer.compare(otra.prioridad, this.prioridad);
    }

    @Override
    public String toString() {
        return descripcion + " (prioridad " + prioridad + ")";
    }
}
