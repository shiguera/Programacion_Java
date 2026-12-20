public class EstadisticasTexto {
    private final int numeroLineas;
    private final int numeroPalabras;
    private final String lineaMasLarga;
    private final int numeroLineaMasLarga;

    public EstadisticasTexto(int numeroLineas, int numeroPalabras,
                              String lineaMasLarga, int numeroLineaMasLarga) {
        this.numeroLineas = numeroLineas;
        this.numeroPalabras = numeroPalabras;
        this.lineaMasLarga = lineaMasLarga;
        this.numeroLineaMasLarga = numeroLineaMasLarga;
    }

    public void imprimir() {
        System.out.println("Número de líneas: " + numeroLineas);
        System.out.println("Número de palabras: " + numeroPalabras);
        System.out.println("Línea más larga (línea " + numeroLineaMasLarga + ", "
                + lineaMasLarga.length() + " caracteres): \"" + lineaMasLarga + "\"");
    }
}
