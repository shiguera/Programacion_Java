import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {

   static long fibonacci(int n) {
      if (n <= 1) return n;
      long a = 0, b = 1;
      for (int i = 2; i <= n; i++) {
         long siguiente = a + b;
         a = b;
         b = siguiente;
      }
      return b;
   }

   public static void main(String[] args) throws Exception {

      // --- Versión paralela con Callable y Future ---
      ExecutorService pool = Executors.newFixedThreadPool(4);
      List<Future<Long>> futuros = new ArrayList<>();

      long inicioParalelo = System.nanoTime();
      for (int n = 1; n <= 10; n++) {
         int valorN = n;
         Callable<Long> tarea = () -> fibonacci(valorN);
         futuros.add(pool.submit(tarea));
      }

      List<Long> resultadosParalelo = new ArrayList<>();
      for (Future<Long> futuro : futuros) {
         resultadosParalelo.add(futuro.get()); // bloquea hasta tener el resultado
      }
      long duracionParalela = System.nanoTime() - inicioParalelo;
      pool.shutdown();

      System.out.println("Resultados (paralelo, en orden): " + resultadosParalelo);
      System.out.println("Tiempo paralelo: " + (duracionParalela / 1000) + " µs");

      // --- Versión secuencial, para comparar ---
      long inicioSecuencial = System.nanoTime();
      List<Long> resultadosSecuencial = new ArrayList<>();
      for (int n = 1; n <= 10; n++) {
         resultadosSecuencial.add(fibonacci(n));
      }
      long duracionSecuencial = System.nanoTime() - inicioSecuencial;

      System.out.println("Resultados (secuencial): " + resultadosSecuencial);
      System.out.println("Tiempo secuencial: " + (duracionSecuencial / 1000) + " µs");

      // Nota (ver README): para un cálculo tan pequeño y rápido como estos
      // 10 primeros Fibonacci, el coste de crear el pool y repartir las
      // tareas entre hilos supera ampliamente el ahorro de paralelizar;
      // la versión secuencial suele ser más rápida en términos absolutos.
      // La ventaja de Callable/Future se nota con tareas mucho más costosas.
   }
}
