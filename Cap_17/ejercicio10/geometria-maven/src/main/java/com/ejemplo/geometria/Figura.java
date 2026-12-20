package com.ejemplo.geometria;

import java.util.List;

public abstract class Figura {

   public abstract double area();

   public abstract double perimetro();

   /**
    * Suma el área de todas las figuras de la lista. Es un método estático
    * de utilidad (no depende de ninguna instancia concreta de Figura) que
    * aprovecha el polimorfismo: no necesita saber si cada elemento es un
    * Circulo, un Rectangulo o cualquier otra subclase futura de Figura.
    */
   public static double areaTotal(List<Figura> figuras) {
      double total = 0;
      for (Figura figura : figuras) {
         total += figura.area();
      }
      return total;
   }

   @Override
   public String toString() {
      return getClass().getSimpleName() + "[área=" + area() + ", perímetro=" + perimetro() + "]";
   }
}
