import java.util.Comparator;

public class ComparadorPorSalarioDescendente implements Comparator<Trabajador> {
    @Override
    public int compare(Trabajador t1, Trabajador t2) {
        return Double.compare(t2.salario(), t1.salario());
    }
}
