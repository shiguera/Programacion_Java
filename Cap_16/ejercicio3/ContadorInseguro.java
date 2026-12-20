public class ContadorInseguro {

   private int valor = 0;

   public void incrementar() {
      valor++; // NO atómico: leer, incrementar, escribir
   }

   public int getValor() {
      return valor;
   }
}
