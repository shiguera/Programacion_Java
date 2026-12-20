public class PruebaConVolatile {

   static volatile boolean ejecutando = true; // volatile: visibilidad garantizada

   public static void main(String[] args) throws InterruptedException {
      Thread hilo = new Thread(() -> {
         while (ejecutando) {
            // el hilo siempre lee el valor actualizado de "ejecutando"
         }
         System.out.println("Hilo detenido correctamente");
      });

      hilo.start();
      Thread.sleep(100);
      ejecutando = false; // el hilo lo verá inmediatamente
      System.out.println("Main: señal enviada");

      hilo.join();
      System.out.println("Hilo principal: el hilo ha terminado con garantías");

      // Nota (ver README): "volatile" garantiza la VISIBILIDAD de la escritura,
      // pero no la ATOMICIDAD de operaciones compuestas como "contador++"
      // (leer + incrementar + escribir). Por eso no habría bastado para
      // resolver la condición de carrera del Ejercicio 16.3: dos hilos podrían
      // seguir leyendo el mismo valor antes de que ninguno escriba el
      // resultado incrementado, perdiendo actualizaciones igualmente.
   }
}
