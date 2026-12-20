import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

   static final int NUM_PETICIONES = 10_000;

   static void procesarPeticion(int id) {
      try {
         // simula una consulta a base de datos
         Thread.sleep(50 + (int) (Math.random() * 151)); // entre 50 y 200 ms
      } catch (InterruptedException e) {
         Thread.currentThread().interrupt();
         return;
      }
      // simula una transformación de datos (trabajo breve de CPU)
      int resultado = 0;
      for (int i = 0; i < 1000; i++) resultado += i * id;
   }

   static long medirConExecutor(ExecutorService executor) throws InterruptedException {
      long inicio = System.nanoTime();
      try (executor) {
         for (int i = 0; i < NUM_PETICIONES; i++) {
            int id = i;
            executor.submit(() -> procesarPeticion(id));
         }
      } // try-with-resources: shutdown() automático y espera a que terminen
      return (System.nanoTime() - inicio) / 1_000_000;
   }

   public static void main(String[] args) throws InterruptedException {

      long tiempoVirtual = medirConExecutor(Executors.newVirtualThreadPerTaskExecutor());
      System.out.println("Virtual Threads (uno por tarea)      : " + tiempoVirtual + " ms");

      long tiempoPool4 = medirConExecutor(Executors.newFixedThreadPool(4));
      System.out.println("Pool de plataforma (4 hilos)          : " + tiempoPool4 + " ms");

      long tiempoPool16 = medirConExecutor(Executors.newFixedThreadPool(16));
      System.out.println("Pool de plataforma (16 hilos)         : " + tiempoPool16 + " ms");

      long tiempoPool100 = medirConExecutor(Executors.newFixedThreadPool(100));
      System.out.println("Pool de plataforma (100 hilos)        : " + tiempoPool100 + " ms");

      // Nota (ver README): con 10.000 peticiones que esperan entre 50 y 200 ms
      // de E/S cada una, los pools de plataforma con pocos hilos (4, 16) deben
      // SERIALIZAR el trabajo en lotes, multiplicando el tiempo total por
      // (10000 / tamaño del pool); el pool de 100 hilos reduce ese efecto,
      // pero sigue lejos de los Virtual Threads, que pueden mantener las
      // 10.000 tareas "en vuelo" a la vez porque cada una libera su hilo de
      // plataforma subyacente mientras espera en Thread.sleep().
   }
}
