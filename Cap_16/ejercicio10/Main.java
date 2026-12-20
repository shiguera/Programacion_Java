import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

   static String limpiar(String linea) {
      // misma normalización que el Ejercicio 14.5: minúsculas y solo letras
      // (incluidas las acentuadas) y espacios sobreviven a la sustitución
      return linea.toLowerCase().replaceAll("[^a-záéíóúñü\\s]", " ");
   }

   // --- Versión secuencial (igual que el Ejercicio 14.5) ---
   static Map<String, Integer> analizarSecuencial(List<String> fragmentos) {
      Map<String, Integer> frecuencias = new TreeMap<>();
      for (String fragmento : fragmentos) {
         for (String palabra : limpiar(fragmento).split("\\s+")) {
            if (!palabra.isEmpty()) {
               frecuencias.put(palabra, frecuencias.getOrDefault(palabra, 0) + 1);
            }
         }
      }
      return frecuencias;
   }

   // --- Versión concurrente: un hilo por fragmento, ConcurrentHashMap<String, AtomicInteger> ---
   static Map<String, Integer> analizarConcurrente(List<String> fragmentos) throws InterruptedException {
      ConcurrentHashMap<String, AtomicInteger> frecuencias = new ConcurrentHashMap<>();
      ExecutorService pool = Executors.newFixedThreadPool(4);

      for (String fragmento : fragmentos) {
         pool.submit(() -> {
            for (String palabra : limpiar(fragmento).split("\\s+")) {
               if (!palabra.isEmpty()) {
                  // computeIfAbsent + incrementAndGet: construcción atómica de
                  // cada entrada y actualización atómica de su contador
                  frecuencias.computeIfAbsent(palabra, k -> new AtomicInteger(0))
                     .incrementAndGet();
               }
            }
         });
      }

      pool.shutdown();
      while (!pool.isTerminated()) {
         Thread.sleep(5);
      }

      // Convertimos a Map<String, Integer> en un TreeMap para poder comparar
      // directamente con el resultado de la versión secuencial (mismo orden,
      // mismos tipos de valor).
      Map<String, Integer> resultado = new TreeMap<>();
      frecuencias.forEach((palabra, contador) -> resultado.put(palabra, contador.get()));
      return resultado;
   }

   public static void main(String[] args) throws IOException, InterruptedException {
      List<String> fragmentos = new ArrayList<>();
      try (BufferedReader lector = new BufferedReader(new FileReader("quijote_parrafos.txt"))) {
         String linea;
         while ((linea = lector.readLine()) != null) {
            if (!linea.isBlank()) {
               fragmentos.add(linea); // cada línea/párrafo es un fragmento independiente
            }
         }
      }
      System.out.println("Fragmentos leídos: " + fragmentos.size());

      Map<String, Integer> resultadoSecuencial = analizarSecuencial(fragmentos);
      Map<String, Integer> resultadoConcurrente = analizarConcurrente(fragmentos);

      System.out.println("¿Resultados idénticos?: "
         + resultadoSecuencial.equals(resultadoConcurrente));

      System.out.println("Total de palabras distintas (secuencial): " + resultadoSecuencial.size());
      System.out.println("Total de palabras distintas (concurrente): " + resultadoConcurrente.size());
   }
}
