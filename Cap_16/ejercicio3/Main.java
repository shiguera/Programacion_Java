public class Main {

   static final int NUM_HILOS = 10;
   static final int INCREMENTOS_POR_HILO = 10_000;

   public static void main(String[] args) throws InterruptedException {

      // --- ContadorInseguro ---
      ContadorInseguro inseguro = new ContadorInseguro();
      Thread[] hilosInseguro = new Thread[NUM_HILOS];
      for (int i = 0; i < NUM_HILOS; i++) {
         hilosInseguro[i] = new Thread(() -> {
            for (int j = 0; j < INCREMENTOS_POR_HILO; j++) {
               inseguro.incrementar();
            }
         });
      }
      for (Thread h : hilosInseguro) h.start();
      for (Thread h : hilosInseguro) h.join();

      System.out.println("ContadorInseguro -> esperado: "
         + (NUM_HILOS * INCREMENTOS_POR_HILO) + ", obtenido: " + inseguro.getValor());

      // --- ContadorSeguro ---
      ContadorSeguro seguro = new ContadorSeguro();
      Thread[] hilosSeguro = new Thread[NUM_HILOS];
      for (int i = 0; i < NUM_HILOS; i++) {
         hilosSeguro[i] = new Thread(() -> {
            for (int j = 0; j < INCREMENTOS_POR_HILO; j++) {
               seguro.incrementar();
            }
         });
      }
      for (Thread h : hilosSeguro) h.start();
      for (Thread h : hilosSeguro) h.join();

      System.out.println("ContadorSeguro   -> esperado: "
         + (NUM_HILOS * INCREMENTOS_POR_HILO) + ", obtenido: " + seguro.getValor());
   }
}
