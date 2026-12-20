import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        Path ruta = Path.of("mensaje.txt");
        String frase = "Ñoño comió jamón";

        try {
            Files.writeString(ruta, frase, StandardCharsets.UTF_8);

            String leidoUtf8 = Files.readString(ruta, StandardCharsets.UTF_8);
            String leidoLatin1 = Files.readString(ruta, StandardCharsets.ISO_8859_1);

            System.out.println("Leído con UTF-8:     " + leidoUtf8);
            System.out.println("Leído con ISO-8859-1: " + leidoLatin1);

        } catch (IOException e) {
            System.out.println("Error de E/S: " + e.getMessage());
        }

        // Explicación de la diferencia:
        //
        // El fichero se ha escrito en UTF-8, donde cada carácter fuera del
        // rango ASCII (la Ñ, la ó, la ó, la ó, la ñ) ocupa DOS bytes, no
        // uno. Al leerlo de nuevo con UTF-8 (la misma codificación con la
        // que se escribió), esos pares de bytes se reinterpretan
        // correctamente como el carácter original: "Ñoño comió jamón".
        //
        // Al leer esos mismos bytes con ISO-8859-1, que es una codificación
        // de UN byte por carácter, cada uno de esos pares de bytes se
        // interpreta como DOS caracteres latinos independientes en lugar
        // de uno solo. El resultado son caracteres extraños ("ÃoÃ±o
        // comiÃ³ jamÃ³n" en este caso concreto, el "mojibake" típico de
        // mezclar codificaciones), porque ISO-8859-1 no tiene forma de
        // saber que esos bytes formaban parte de una secuencia multibyte
        // de UTF-8: los interpreta uno a uno, tal cual.
    }
}
