import java.util.Random;
import java.util.concurrent.CompletableFuture;

public class Main {

   static final Random random = new Random();

   static int consultarTemperatura() {
      esperarAleatorio();
      if (random.nextInt(10) == 0) { // ~10% de fallos simulados
         throw new RuntimeException("Sensor de temperatura no responde");
      }
      return 15 + random.nextInt(20); // entre 15 y 34 ºC
   }

   static int consultarHumedad() {
      esperarAleatorio();
      if (random.nextInt(10) == 0) {
         throw new RuntimeException("Sensor de humedad no responde");
      }
      return 30 + random.nextInt(60); // entre 30 y 89 %
   }

   static double consultarPresion() {
      esperarAleatorio();
      if (random.nextInt(10) == 0) {
         throw new RuntimeException("Sensor de presión no responde");
      }
      return 990 + random.nextInt(40); // entre 990 y 1029 hPa
   }

   static void esperarAleatorio() {
      try {
         Thread.sleep(100 + random.nextInt(201)); // entre 100 y 300 ms
      } catch (InterruptedException e) {
         Thread.currentThread().interrupt();
      }
   }

   public static void main(String[] args) throws Exception {

      CompletableFuture<Integer> temperatura = CompletableFuture
         .supplyAsync(Main::consultarTemperatura)
         .exceptionally(e -> {
            System.out.println("Aviso: " + e.getCause().getMessage() + " -> usando valor por defecto");
            return -1; // valor por defecto si falla
         });

      CompletableFuture<Integer> humedad = CompletableFuture
         .supplyAsync(Main::consultarHumedad)
         .exceptionally(e -> {
            System.out.println("Aviso: " + e.getCause().getMessage() + " -> usando valor por defecto");
            return -1;
         });

      CompletableFuture<Double> presion = CompletableFuture
         .supplyAsync(Main::consultarPresion)
         .exceptionally(e -> {
            System.out.println("Aviso: " + e.getCause().getMessage() + " -> usando valor por defecto");
            return -1.0;
         });

      // Combinamos temperatura y humedad primero, y el resultado con la presión
      CompletableFuture<String> informe = temperatura
         .thenCombine(humedad, (t, h) -> "Temperatura: " + t + "°C, Humedad: " + h + "%")
         .thenCombine(presion, (parcial, p) -> parcial + ", Presión: " + p + " hPa");

      System.out.println("Consultando las tres fuentes en paralelo...");
      System.out.println("Informe meteorológico -> " + informe.get());
   }
}
