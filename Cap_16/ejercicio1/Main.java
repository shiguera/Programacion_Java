public class Main {

   public static void main(String[] args) throws InterruptedException {

      Runnable tareaNumeros = () -> {
         for (int i = 1; i <= 10; i++) {
            System.out.println("Números: " + i);
            try {
               Thread.sleep(100);
            } catch (InterruptedException e) {
               Thread.currentThread().interrupt();
               return;
            }
         }
      };

      Runnable tareaLetras = () -> {
         for (char c = 'a'; c <= 'j'; c++) {
            System.out.println("Letras: " + c);
            try {
               Thread.sleep(150);
            } catch (InterruptedException e) {
               Thread.currentThread().interrupt();
               return;
            }
         }
      };

      Thread hiloNumeros = new Thread(tareaNumeros, "HiloNumeros");
      Thread hiloLetras = new Thread(tareaLetras, "HiloLetras");

      hiloNumeros.start();
      hiloLetras.start();

      // El hilo principal espera a que ambos terminen antes de continuar
      hiloNumeros.join();
      hiloLetras.join();

      System.out.println("Programa terminado");
   }
}
