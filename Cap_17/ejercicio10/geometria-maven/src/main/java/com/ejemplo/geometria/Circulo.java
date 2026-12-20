package com.ejemplo.geometria;

/** Círculo definido por su centro y su radio. */
public class Circulo extends Figura {

   private final Punto centro;
   private final double radio;

   public Circulo(Punto centro, double radio) {
      if (radio <= 0) {
         throw new IllegalArgumentException("El radio debe ser positivo: " + radio);
      }
      this.centro = centro;
      this.radio = radio;
   }

   @Override
   public double area() {
      return Math.PI * radio * radio;
   }

   @Override
   public double perimetro() {
      return 2 * Math.PI * radio;
   }

   public Punto getCentro() {
      return centro;
   }

   public double getRadio() {
      return radio;
   }
}
