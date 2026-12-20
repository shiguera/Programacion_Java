import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RectanguloTest {

   private Rectangulo rectangulo;

   @BeforeEach
   void inicializar() {
      rectangulo = new Rectangulo(4, 3);
   }

   @Test
   void areaDebeSerBasePorAltura() {
      assertEquals(12.0, rectangulo.area(), 1e-9);
   }

   @Test
   void perimetroDebeSerDosPorBaseMasAltura() {
      assertEquals(14.0, rectangulo.perimetro(), 1e-9);
   }

   @Test
   void dosRectangulosConMismasDimensionesSonIguales() {
      Rectangulo otro = new Rectangulo(4, 3);
      assertEquals(rectangulo, otro);
   }

   @Test
   void baseNegativaDebeProducirExcepcion() {
      assertThrows(IllegalArgumentException.class, () -> new Rectangulo(-4, 3));
   }

   @Test
   void alturaNegativaDebeProducirExcepcion() {
      assertThrows(IllegalArgumentException.class, () -> new Rectangulo(4, -3));
   }
}
