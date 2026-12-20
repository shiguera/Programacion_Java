public class PruebaSinVolatile {

   static boolean ejecutando = true; // sin volatile: problema de visibilidad

   public static void main(String[] args) throws InterruptedException {
      Thread hilo = new Thread(() -> {
         while (ejecutando) {
            // bucle activo: puede no terminar nunca si el hilo cachea
            // el valor de "ejecutando" y nunca vuelve a leerlo de memoria
         }
         System.out.println("Hilo detenido");
      });

      hilo.start();
      Thread.sleep(100);
      ejecutando = false; // puede que el hilo no lo vea nunca
      System.out.println("Main: señal enviada");

      // Esperamos como máximo 3 segundos: si el hilo no ha terminado,
      // es la demostración de que no ha visto el cambio de "ejecutando".
      hilo.join(3000);
      if (hilo.isAlive()) {
         System.out.println("El hilo secundario sigue vivo tras 3 s: "
            + "no ha visto el cambio de 'ejecutando' (problema de visibilidad)");
         System.exit(0); // el hilo es un bucle activo sin fin: forzamos la salida
      } else {
         System.out.println("El hilo secundario terminó correctamente "
            + "(en esta ejecución concreta sí vio el cambio, pero no está garantizado)");
      }
   }
}
