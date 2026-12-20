public class Main {

   static final int NUM_HILOS = 10;
   static final int INCREMENTOS_POR_HILO = 10_000;
   static final int ESPERADO = NUM_HILOS * INCREMENTOS_POR_HILO;

   // Necesita las clases ContadorInseguro y ContadorSeguro del Ejercicio 16.3;
   // se copian en esta misma carpeta porque cada ejercicio se compila de
   // forma independiente.
   public static void main(String[] args) throws InterruptedException {
      ejecutarInseguro();
      ejecutarSincronizado();
      ejecutarAtomico();
   }

   static void ejecutarInseguro() throws InterruptedException {
      ContadorInseguro contador = new ContadorInseguro();
      long inicio = System.nanoTime();
      Thread[] hilos = new Thread[NUM_HILOS];
      for (int i = 0; i < NUM_HILOS; i++) {
         hilos[i] = new Thread(() -> {
            for (int j = 0; j < INCREMENTOS_POR_HILO; j++) contador.incrementar();
         });
      }
      for (Thread h : hilos) h.start();
      for (Thread h : hilos) h.join();
      long duracionMs = (System.nanoTime() - inicio) / 1_000_000;
      System.out.println("Insegura      -> esperado: " + ESPERADO
         + ", obtenido: " + contador.getValor() + ", tiempo: " + duracionMs + " ms");
   }

   static void ejecutarSincronizado() throws InterruptedException {
      ContadorSeguro contador = new ContadorSeguro();
      long inicio = System.nanoTime();
      Thread[] hilos = new Thread[NUM_HILOS];
      for (int i = 0; i < NUM_HILOS; i++) {
         hilos[i] = new Thread(() -> {
            for (int j = 0; j < INCREMENTOS_POR_HILO; j++) contador.incrementar();
         });
      }
      for (Thread h : hilos) h.start();
      for (Thread h : hilos) h.join();
      long duracionMs = (System.nanoTime() - inicio) / 1_000_000;
      System.out.println("synchronized  -> esperado: " + ESPERADO
         + ", obtenido: " + contador.getValor() + ", tiempo: " + duracionMs + " ms");
   }

   static void ejecutarAtomico() throws InterruptedException {
      ContadorAtomico contador = new ContadorAtomico();
      long inicio = System.nanoTime();
      Thread[] hilos = new Thread[NUM_HILOS];
      for (int i = 0; i < NUM_HILOS; i++) {
         hilos[i] = new Thread(() -> {
            for (int j = 0; j < INCREMENTOS_POR_HILO; j++) contador.incrementar();
         });
      }
      for (Thread h : hilos) h.start();
      for (Thread h : hilos) h.join();
      long duracionMs = (System.nanoTime() - inicio) / 1_000_000;
      System.out.println("AtomicInteger -> esperado: " + ESPERADO
         + ", obtenido: " + contador.getValor() + ", tiempo: " + duracionMs + " ms");
   }
}
