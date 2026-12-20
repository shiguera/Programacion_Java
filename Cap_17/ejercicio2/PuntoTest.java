import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PuntoTest {

   @Test
   void propiedadesDeLaDistancia() {
      Punto origen = new Punto(0, 0);
      Punto p1 = new Punto(3, 4);

      assertAll("distancia",
         () -> assertEquals(5.0, origen.distancia(p1), 1e-9),
         () -> assertEquals(0.0, origen.distancia(origen), 1e-9),
         () -> assertEquals(origen.distancia(p1), p1.distancia(origen), 1e-9)
      );
   }
}
