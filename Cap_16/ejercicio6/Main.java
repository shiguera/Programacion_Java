import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

   static final int NUM_DESCARGAS = 20;
   static final int TAMANO_POOL = 4;

   static final AtomicInteger descargasActivas = new AtomicInteger(0);
   static final AtomicInteger maximoObservado = new AtomicInteger(0);
   static final Random random = new Random();

   static void descargar(int id) {
      int activasAhora = descargasActivas.incrementAndGet();
      // actualizamos el máximo observado de forma atómica (compare-and-set)
      maximoObservado.updateAndGet(max -> Math.max(max, activasAhora));

      int duracion = 100 + random.nextInt(401); // entre 100 y 500 ms
      System.out.println("Descarga " + id + " iniciada ("
         + Thread.currentThread().getName() + "), duración estimada: " + duracion + " ms");
      try {
         Thread.sleep(duracion);
      } catch (InterruptedException e) {
         Thread.currentThread().interrupt();
      } finally {
         descargasActivas.decrementAndGet();
      }
      System.out.println("Descarga " + id + " finalizada");
   }

   public static void main(String[] args) throws InterruptedException {
      ExecutorService pool = Executors.newFixedThreadPool(TAMANO_POOL);

      for (int i = 1; i <= NUM_DESCARGAS; i++) {
         int id = i;
         pool.submit(() -> descargar(id));
      }

      pool.shutdown();
      while (!pool.isTerminated()) {
         Thread.sleep(10);
      }

      System.out.println("Todas las descargas han terminado.");
      System.out.println("Máximo de descargas activas simultáneamente: "
         + maximoObservado.get() + " (pool de tamaño " + TAMANO_POOL + ")");
   }
}
