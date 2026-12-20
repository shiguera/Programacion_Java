public class Alumno {
    private final String nombre;
    private final double[] notas;

    public Alumno(String nombre, double[] notas) {
        this.nombre = nombre;
        this.notas = notas;
    }

    public String getNombre() {
        return nombre;
    }

    public double[] getNotas() {
        return notas;
    }

    public double getMedia() {
        double suma = 0.0;
        for (double n : notas) {
            suma += n;
        }
        return suma / notas.length;
    }
}
