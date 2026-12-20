import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("--- quijote_lineas.txt ---");
            EstadisticasTexto statsLineas = LectorQuijote.analizar("quijote_lineas.txt");
            statsLineas.imprimir();

            System.out.println();
            System.out.println("--- quijote_parrafos.txt ---");
            EstadisticasTexto statsParrafos = LectorQuijote.analizar("quijote_parrafos.txt");
            statsParrafos.imprimir();

        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
        }

        // Comparación (apartado b del enunciado):
        //
        // El número de líneas difiere mucho entre ambas versiones: en
        // quijote_lineas.txt el texto está partido en líneas de anchura
        // fija (unos 40 caracteres), así que un mismo párrafo ocupa varias
        // líneas; en quijote_parrafos.txt cada párrafo completo es una
        // única línea, así que hay tantas líneas como párrafos.
        //
        // La línea más larga también difiere por la misma razón: en
        // quijote_lineas.txt ninguna línea supera el ancho fijo de
        // partición (unos 40 caracteres), mientras que en
        // quijote_parrafos.txt la línea más larga es el párrafo completo
        // más largo, de varios cientos de caracteres.
        //
        // El número total de palabras, en cambio, debería coincidir en
        // ambos ficheros: partir el texto en líneas de anchura fija no
        // añade ni quita ninguna palabra, solo cambia dónde se producen
        // los saltos de línea. Si el recuento no coincide exactamente,
        // suele deberse a cómo se cuenta (o no) la línea en blanco final.
    }
}
