public class Intervalo implements Comparable<Intervalo> {
    private double inicio;
    private double fin;

    public Intervalo(double inicio, double fin) {
        this.inicio = inicio;
        this.fin = fin;
    }

    public double getInicio() {
        return inicio;
    }

    public double getFin() {
        return fin;
    }

    public double getLongitud() {
        return fin - inicio;
    }

    @Override
    public int compareTo(Intervalo otro) {
        return Double.compare(this.getLongitud(), otro.getLongitud());
    }

    @Override
    public String toString() {
        return "[" + inicio + ", " + fin + "] (longitud " + getLongitud() + ")";
    }
}
