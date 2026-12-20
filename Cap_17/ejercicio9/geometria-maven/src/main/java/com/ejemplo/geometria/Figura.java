package com.ejemplo.geometria;

public abstract class Figura {

   public abstract double area();

   public abstract double perimetro();

   @Override
   public String toString() {
      return getClass().getSimpleName() + "[área=" + area() + ", perímetro=" + perimetro() + "]";
   }
}
