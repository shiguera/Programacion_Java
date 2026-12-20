import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CuentaBancariaTest {

   private CuentaBancaria cuenta;

   @BeforeEach
   void inicializar() {
      cuenta = new CuentaBancaria(100.0);
   }

   @Test
   void ingresarAumentaElSaldo() {
      cuenta.ingresar(50.0);
      assertEquals(150.0, cuenta.getSaldo(), 1e-9);
   }

   @Test
   void retirarDisminuyeElSaldo() {
      cuenta.retirar(30.0);
      assertEquals(70.0, cuenta.getSaldo(), 1e-9);
   }

   @Test
   void ingresarCantidadNegativaLanzaExcepcion() {
      IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
         () -> cuenta.ingresar(-10.0));
      assertTrue(ex.getMessage().contains("negativa"));
   }

   @Test
   void retirarCantidadNegativaLanzaExcepcion() {
      IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
         () -> cuenta.retirar(-10.0));
      assertTrue(ex.getMessage().contains("negativa"));
   }

   @Test
   void retirarMasDelSaldoDisponibleLanzaExcepcion() {
      IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
         () -> cuenta.retirar(200.0));
      assertTrue(ex.getMessage().contains("insuficiente"));
   }

   @Test
   void saldoInicialNegativoLanzaExcepcion() {
      assertThrows(IllegalArgumentException.class, () -> new CuentaBancaria(-5.0));
   }
}
