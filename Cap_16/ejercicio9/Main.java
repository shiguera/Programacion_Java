import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

   static final int NUM_MENSAJES = 30;
   static final int NUM_CONSUMIDORES = 3;
   static final String SEÑAL_FIN = "FIN";

   public static void main(String[] args) throws InterruptedException {

      BlockingQueue<String> cola = new LinkedBlockingQueue<>();
      AtomicInteger totalProcesados = new AtomicInteger(0);
      Random random = new Random();

      // Productor: genera NUM_MENSAJES mensajes a intervalos irregulares
      Thread productor = new Thread(() -> {
         for (int i = 1; i <= NUM_MENSAJES; i++) {
            String mensaje = "MSG-" + i + ":contenido-" + i;
            try {
               cola.put(mensaje);
               Thread.sleep(random.nextInt(30)); // intervalo irregular
            } catch (InterruptedException e) {
               Thread.currentThread().interrupt();
               return;
            }
         }
         // una señal de FIN por cada consumidor, para que todos puedan parar
         for (int i = 0; i < NUM_CONSUMIDORES; i++) {
            try {
               cola.put(SEÑAL_FIN);
            } catch (InterruptedException e) {
               Thread.currentThread().interrupt();
               return;
            }
         }
      }, "Productor");

      // Consumidores: procesan mensajes concurrentemente hasta ver FIN
      Thread[] consumidores = new Thread[NUM_CONSUMIDORES];
      for (int c = 0; c < NUM_CONSUMIDORES; c++) {
         int idConsumidor = c + 1;
         consumidores[c] = new Thread(() -> {
            int procesadosPorEsteConsumidor = 0;
            while (true) {
               try {
                  String mensaje = cola.take();
                  if (SEÑAL_FIN.equals(mensaje)) {
                     break;
                  }
                  procesadosPorEsteConsumidor++;
                  totalProcesados.incrementAndGet();
                  System.out.println("Consumidor-" + idConsumidor + " procesó: "
                     + mensaje + " (lleva " + procesadosPorEsteConsumidor + ")");
               } catch (InterruptedException e) {
                  Thread.currentThread().interrupt();
                  return;
               }
            }
            System.out.println("Consumidor-" + idConsumidor + " terminado, total procesados: "
               + procesadosPorEsteConsumidor);
         }, "Consumidor-" + idConsumidor);
      }

      productor.start();
      for (Thread consumidor : consumidores) consumidor.start();

      productor.join();
      for (Thread consumidor : consumidores) consumidor.join();

      System.out.println("Mensajes generados: " + NUM_MENSAJES
         + ", mensajes procesados en total: " + totalProcesados.get());
   }
}
