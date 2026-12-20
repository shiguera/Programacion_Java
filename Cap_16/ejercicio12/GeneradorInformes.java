import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Hilo dedicado a generar informes periódicos. Se detiene limpiamente
 * comprobando isInterrupted() en el bucle y gestionando InterruptedException
 * al despertar de sleep(), siguiendo la recomendación del Apartado 16.3.1:
 * nunca ignorar la interrupción.
 */
public class GeneradorInformes extends Thread {

   private final MonitorDispositivos monitor;
   private final int intervaloMs;
   private final AtomicBoolean enEjecucion = new AtomicBoolean(true);

   public GeneradorInformes(MonitorDispositivos monitor, int intervaloMs) {
      super("GeneradorInformes");
      this.monitor = monitor;
      this.intervaloMs = intervaloMs;
   }

   @Override
   public void run() {
      while (enEjecucion.get() && !isInterrupted()) {
         long activos = monitor.contarActivos();
         long inactivos = monitor.contarInactivos();
         System.out.println("[Informe] Activos: " + activos + " | Inactivos: " + inactivos);
         try {
            Thread.sleep(intervaloMs);
         } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
         }
      }
      System.out.println("[Informe] Generador de informes detenido");
   }

   public void detener() {
      enEjecucion.set(false);
      this.interrupt();
   }
}
