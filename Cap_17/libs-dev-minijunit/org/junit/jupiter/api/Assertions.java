package org.junit.jupiter.api;

import org.junit.jupiter.api.function.Executable;

/**
 * Stand-in local de org.junit.jupiter.api.Assertions con las mismas firmas
 * que la clase real de JUnit 5, para poder compilar y ejecutar las pruebas
 * de este capítulo sin acceso a Internet (ver README del Capítulo 17).
 */
public final class Assertions {

   private Assertions() {}

   public static void assertEquals(Object esperado, Object real) {
      if (esperado == null ? real != null : !esperado.equals(real)) {
         throw new AssertionError("esperado: <" + esperado + "> pero fue: <" + real + ">");
      }
   }

   public static void assertEquals(Object esperado, Object real, String mensaje) {
      if (esperado == null ? real != null : !esperado.equals(real)) {
         throw new AssertionError(mensaje + " ==> esperado: <" + esperado + "> pero fue: <" + real + ">");
      }
   }

   public static void assertEquals(double esperado, double real, double delta) {
      if (Math.abs(esperado - real) > delta) {
         throw new AssertionError("esperado: <" + esperado + "> pero fue: <" + real
            + "> (delta permitido: " + delta + ")");
      }
   }

   public static void assertEquals(double esperado, double real, double delta, String mensaje) {
      if (Math.abs(esperado - real) > delta) {
         throw new AssertionError(mensaje + " ==> esperado: <" + esperado + "> pero fue: <" + real
            + "> (delta permitido: " + delta + ")");
      }
   }

   public static void assertNotEquals(Object esperado, Object real) {
      if (esperado == null ? real == null : esperado.equals(real)) {
         throw new AssertionError("se esperaba que fueran distintos, pero ambos son: <" + real + ">");
      }
   }

   public static void assertTrue(boolean condicion) {
      if (!condicion) throw new AssertionError("se esperaba true pero fue false");
   }

   public static void assertTrue(boolean condicion, String mensaje) {
      if (!condicion) throw new AssertionError(mensaje);
   }

   public static void assertFalse(boolean condicion) {
      if (condicion) throw new AssertionError("se esperaba false pero fue true");
   }

   public static void assertFalse(boolean condicion, String mensaje) {
      if (condicion) throw new AssertionError(mensaje);
   }

   public static void assertNull(Object objeto) {
      if (objeto != null) throw new AssertionError("se esperaba null pero fue: <" + objeto + ">");
   }

   public static void assertNotNull(Object objeto) {
      if (objeto == null) throw new AssertionError("se esperaba un valor no nulo");
   }

   @SuppressWarnings("unchecked")
   public static <T extends Throwable> T assertThrows(Class<T> tipoEsperado, Executable ejecutable) {
      try {
         ejecutable.execute();
      } catch (Throwable lanzada) {
         if (tipoEsperado.isInstance(lanzada)) {
            return (T) lanzada;
         }
         throw new AssertionError("se esperaba " + tipoEsperado.getName()
            + " pero se lanzó " + lanzada.getClass().getName(), lanzada);
      }
      throw new AssertionError("se esperaba que se lanzara " + tipoEsperado.getName()
         + " pero no se lanzó ninguna excepción");
   }

   public static void assertAll(String heading, Executable... ejecutables) {
      StringBuilder fallos = new StringBuilder();
      int numFallos = 0;
      for (Executable ejecutable : ejecutables) {
         try {
            ejecutable.execute();
         } catch (Throwable t) {
            numFallos++;
            fallos.append("\n  - ").append(t.getMessage());
         }
      }
      if (numFallos > 0) {
         throw new AssertionError(heading + " (" + numFallos + " fallo(s)):" + fallos);
      }
   }

   public static void assertAll(Executable... ejecutables) {
      assertAll("assertAll", ejecutables);
   }
}
