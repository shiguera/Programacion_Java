import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        String contenido = Files.readString(Path.of("quijote_parrafos.txt"));
        AnalizadorTexto analizador = new AnalizadorTexto(contenido);

        System.out.println("Total de palabras: " + analizador.contarPalabras());

        System.out.println("5 palabras más frecuentes: " + analizador.palabrasMasFrecuentes(5));

        analizador.longitudMediaPalabra()
                .ifPresent(media -> System.out.printf("Longitud media de palabra: %.2f%n", media));

        var porInicial = analizador.palabrasPorLetraInicial();
        System.out.println("Palabras que empiezan por 'a': " + porInicial.get('a'));
        System.out.println("Número de letras iniciales distintas: " + porInicial.size());
    }
}
