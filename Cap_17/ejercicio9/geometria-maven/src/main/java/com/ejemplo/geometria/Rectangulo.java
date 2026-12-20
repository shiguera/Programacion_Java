package com.ejemplo.geometria;

public class Rectangulo extends Figura {

   private final double base;
   private final double altura;

   public Rectangulo(double base, double altura) {
      if (base <= 0) {
         throw new IllegalArgumentException("La base debe ser positiva: " + base);
      }
      if (altura <= 0) {
         throw new IllegalArgumentException("La altura debe ser positiva: " + altura);
      }
      this.base = base;
      this.altura = altura;
   }

   @Override
   public double area() {
      return base * altura;
   }

   @Override
   public double perimetro() {
      return 2 * (base + altura);
   }

   public double getBase() {
      return base;
   }

   public double getAltura() {
      return altura;
   }
}
