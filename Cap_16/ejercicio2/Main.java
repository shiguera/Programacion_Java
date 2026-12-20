public class Main {

   public static void main(String[] args) throws InterruptedException {

      Thread hilo = new Thread(() -> {
         try {
            Thread.sleep(2000); // tarea "larga": 2 segundos
         } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
         }
      }, "HiloLargo");

      System.out.println("Antes de start(): " + hilo.getState());

      hilo.start();
      // Inmediatamente después de start(): lo normal es ver RUNNABLE, aunque
      // en teoría podría haber avanzado ya a TIMED_WAITING si el planificador
      // no le ha dado tiempo de CPU todavía a este hilo principal.
      System.out.println("Inmediatamente después de start(): " + hilo.getState());

      Thread.sleep(200); // dar tiempo a que el hilo entre en el sleep(2000)
      System.out.println("Mientras el hilo duerme: " + hilo.getState());

      hilo.join();
      System.out.println("Después de join(): " + hilo.getState());
   }
}
