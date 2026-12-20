import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Casos límite de la clase Pila<T> de capacidad fija, escrita originalmente
 * en el Ejercicio 13.10 para ilustrar el borrado de tipos. Se eligió esta
 * clase porque, a diferencia de la Pila<T> sin límite del Ejercicio 17.4
 * (apoyada en ArrayDeque), aquí el propio autor de la clase tuvo que decidir
 * qué ocurre en los extremos del rango válido (pila vacía, pila llena,
 * capacidad mínima), que es exactamente el tipo de decisión que este
 * ejercicio pide poner a prueba.
 */
class PilaCasosLimiteTest {

   @Test
   @DisplayName("Caso límite: una pila recién creada está vacía y no llena")
   void pilaRecienCreadaEstaVacia() {
      Pila<String> pila = new Pila<>(5);
      assertTrue(pila.estaVacia());
      assertFalse(pila.estaLlena());
   }

   @Test
   @DisplayName("Caso límite: desapilar() sobre una pila vacía lanza IllegalStateException")
   void desapilarSobrePilaVaciaLanzaExcepcion() {
      Pila<String> pila = new Pila<>(5);
      assertThrows(IllegalStateException.class, pila::desapilar);
   }

   @Test
   @DisplayName("Caso límite: tope() sobre una pila vacía lanza IllegalStateException")
   void topeSobrePilaVaciaLanzaExcepcion() {
      Pila<String> pila = new Pila<>(5);
      assertThrows(IllegalStateException.class, pila::tope);
   }

   @Test
   @DisplayName("Caso límite: apilar() sobre una pila llena lanza IllegalStateException")
   void apilarSobrePilaLlenaLanzaExcepcion() {
      Pila<Integer> pila = new Pila<>(2);
      pila.apilar(1);
      pila.apilar(2);
      assertTrue(pila.estaLlena());
      assertThrows(IllegalStateException.class, () -> pila.apilar(3));
   }

   @Test
   @DisplayName("Caso límite: capacidad 0 significa que la pila está vacía y llena a la vez")
   void capacidadCeroEstaVaciaYLlenaALaVez() {
      // Caso límite no evidente a primera vista: con capacidad 0, el array
      // interno tiene longitud 0, así que "cantidad == 0" hace que
      // estaVacia() y estaLlena() sean ambas true simultáneamente. No es un
      // error de la implementación, sino una consecuencia lógica correcta
      // de una pila que nunca puede contener ningún elemento.
      Pila<Integer> pila = new Pila<>(0);
      assertTrue(pila.estaVacia());
      assertTrue(pila.estaLlena());
      assertThrows(IllegalStateException.class, () -> pila.apilar(1));
   }

   @Test
   @DisplayName("Caso límite: capacidad 1 admite exactamente un elemento")
   void capacidadUnoAdmiteUnSoloElemento() {
      Pila<Integer> pila = new Pila<>(1);
      pila.apilar(42);
      assertTrue(pila.estaLlena());
      assertEquals(42, pila.tope());
      assertEquals(42, pila.desapilar());
      assertTrue(pila.estaVacia());
   }

   @Test
   @DisplayName("Caso límite: apilar null es válido (T es una referencia, no un primitivo)")
   void apilarNullEsValido() {
      Pila<String> pila = new Pila<>(3);
      pila.apilar(null);
      assertFalse(pila.estaVacia());
      assertNull(pila.tope());
      assertNull(pila.desapilar());
   }
}
