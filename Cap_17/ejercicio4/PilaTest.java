import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class PilaTest {

   private Pila<Integer> pila;
   private String nombrePruebaActual;

   @BeforeEach
   void inicializar() {
      pila = new Pila<>();
   }

   @AfterEach
   void informar() {
      // @AfterEach no recibe el nombre del método como parámetro en JUnit 5
      // (a diferencia de @BeforeEach/@AfterEach de JUnit 4 con TestName),
      // así que cada prueba registra su propio nombre en el campo
      // "nombrePruebaActual" antes de terminar, para poder informar aquí.
      System.out.println("Prueba finalizada: " + nombrePruebaActual);
   }

   @Test
   void pilaRecienCreadaEstaVacia() {
      nombrePruebaActual = "pilaRecienCreadaEstaVacia";
      assertTrue(pila.isEmpty());
   }

   @Test
   void pushAñadeUnElementoEnLaCima() {
      nombrePruebaActual = "pushAñadeUnElementoEnLaCima";
      pila.push(1);
      pila.push(2);
      assertEquals(2, pila.peek());
      assertEquals(2, pila.size());
   }

   @Test
   void popDevuelveYEliminaLaCima() {
      nombrePruebaActual = "popDevuelveYEliminaLaCima";
      pila.push(1);
      pila.push(2);
      assertEquals(2, pila.pop());
      assertEquals(1, pila.pop());
      assertTrue(pila.isEmpty());
   }

   @Test
   void peekNoEliminaElElemento() {
      nombrePruebaActual = "peekNoEliminaElElemento";
      pila.push(5);
      assertEquals(5, pila.peek());
      assertEquals(1, pila.size());
   }

   @Test
   void popSobrePilaVaciaLanzaExcepcion() {
      nombrePruebaActual = "popSobrePilaVaciaLanzaExcepcion";
      assertThrows(NoSuchElementException.class, () -> pila.pop());
   }

   @Test
   @Disabled("Pendiente: el libro aún no ha presentado un método clear() en "
      + "ninguna de las colecciones estudiadas; se añadirá cuando se decida "
      + "si Pila<T> debe ofrecerlo")
   void clearVaciaLaPila() {
      nombrePruebaActual = "clearVaciaLaPila";
      pila.push(1);
      // pila.clear();
      // assertTrue(pila.isEmpty());
   }
}
