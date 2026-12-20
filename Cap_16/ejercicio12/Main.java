import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

   public static void main(String[] args) throws InterruptedException {

      List<String> dispositivos = List.of(
         "192.168.1.1", "192.168.1.2", "192.168.1.3",
         "192.168.1.4", "192.168.1.5"
      );

      MonitorDispositivos monitor = new MonitorDispositivos(dispositivos);

      // Un Virtual Thread por dispositivo: son muchos y pasan casi todo
      // el tiempo esperando (E/S simulada), el caso de uso ideal para
      // Virtual Threads descrito en el Apartado 16.4.
      ExecutorService poolVirtual = Executors.newVirtualThreadPerTaskExecutor();
      for (String ip : dispositivos) {
         monitor.iniciarComprobacion(poolVirtual, ip);
      }

      GeneradorInformes informes = new GeneradorInformes(monitor, 400);
      informes.start();

      // Dejamos el sistema funcionando un tiempo y después lo detenemos
      // limpiamente mediante señales de interrupción / banderas atómicas.
      Thread.sleep(2500);

      System.out.println("Deteniendo el sistema...");
      monitor.detener();
      informes.detener();
      poolVirtual.shutdown();
      poolVirtual.awaitTermination(2, java.util.concurrent.TimeUnit.SECONDS);
      informes.join();

      System.out.println("Estado final:");
      monitor.getEstadoActual().forEach(e ->
         System.out.println("  " + e.direccionIp() + " -> "
            + (e.activo() ? "activo" : "inactivo") + " (última comprobación: "
            + e.ultimaComprobacion() + ")"));

      System.out.println("Sistema detenido correctamente");
   }
}
