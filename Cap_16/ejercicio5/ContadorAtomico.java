import java.util.concurrent.atomic.AtomicInteger;

public class ContadorAtomico {

   private final AtomicInteger valor = new AtomicInteger(0);

   public void incrementar() {
      valor.incrementAndGet(); // atómico: no necesita synchronized
   }

   public int getValor() {
      return valor.get();
   }
}
