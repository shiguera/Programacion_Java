import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Encapsula el estado compartido (el mapa de dispositivos) y el control de
 * parada, con una interfaz clara para el resto del programa: nadie fuera de
 * esta clase accede directamente al ConcurrentHashMap.
 */
public class MonitorDispositivos {

   private final ConcurrentHashMap<String, EstadoDispositivo> dispositivos = new ConcurrentHashMap<>();
   private final AtomicBoolean enEjecucion = new AtomicBoolean(true);
   private final Random random = new Random();

   public MonitorDispositivos(List<String> direccionesIp) {
      // estado inicial: todos "activos" hasta la primera comprobación real
      for (String ip : direccionesIp) {
         dispositivos.put(ip, new EstadoDispositivo(ip, true, LocalDateTime.now()));
      }
   }

   /** Lanza un Virtual Thread que comprueba periódicamente un dispositivo. */
   public void iniciarComprobacion(ExecutorService poolVirtual, String ip) {
      poolVirtual.submit(() -> {
         while (enEjecucion.get() && !Thread.currentThread().isInterrupted()) {
            try {
               // simula el tiempo que tarda la comprobación (p. ej. un ping)
               Thread.sleep(200 + random.nextInt(300));
            } catch (InterruptedException e) {
               Thread.currentThread().interrupt();
               return;
            }
            boolean resultado = random.nextInt(10) > 1; // ~80% de probabilidad de estar activo
            dispositivos.put(ip, new EstadoDispositivo(ip, resultado, LocalDateTime.now()));
         }
      });
   }

   /** Devuelve una foto del estado actual (copia inmutable del mapa). */
   public List<EstadoDispositivo> getEstadoActual() {
      return List.copyOf(dispositivos.values());
   }

   public long contarActivos() {
      return dispositivos.values().stream().filter(EstadoDispositivo::activo).count();
   }

   public long contarInactivos() {
      return dispositivos.values().stream().filter(d -> !d.activo()).count();
   }

   /** Señala a todos los hilos de comprobación que deben detenerse. */
   public void detener() {
      enEjecucion.set(false);
   }
}
