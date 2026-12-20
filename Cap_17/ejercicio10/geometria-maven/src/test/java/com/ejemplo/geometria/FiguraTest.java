package com.ejemplo.geometria;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class FiguraTest {

   private List<Figura> figuras;

   @BeforeEach
   void inicializar() {
      figuras = new ArrayList<>();
      figuras.add(new Circulo(new Punto(0, 0), 2.0));
      figuras.add(new Circulo(new Punto(1, 1), 5.0));
      figuras.add(new Circulo(new Punto(-2, 3), 1.5));
      figuras.add(new Rectangulo(4, 3));
      figuras.add(new Rectangulo(10, 2));
      figuras.add(new Rectangulo(1, 1));
   }

   @Test
   @DisplayName("Todas las áreas de la lista son positivas")
   void todasLasAreasSonPositivas() {
      assertTrue(figuras.stream().allMatch(f -> f.area() > 0));
   }

   @Test
   @DisplayName("Todos los perímetros de la lista son mayores que cero")
   void todosLosPerimetrosSonMayoresQueCero() {
      assertTrue(figuras.stream().allMatch(f -> f.perimetro() > 0));
   }

   @Test
   @DisplayName("El toString() de cada figura contiene el nombre de su tipo")
   void toStringContieneElNombreDelTipo() {
      assertTrue(figuras.stream().allMatch(f ->
         f.toString().contains(f.getClass().getSimpleName())));
   }
}
