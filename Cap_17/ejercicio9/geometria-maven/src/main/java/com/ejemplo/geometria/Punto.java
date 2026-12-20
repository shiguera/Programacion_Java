package com.ejemplo.geometria;

public class Punto {

   private final double x;
   private final double y;

   public Punto(double x, double y) {
      this.x = x;
      this.y = y;
   }

   public double getX() {
      return x;
   }

   public double getY() {
      return y;
   }

   public double distancia(Punto otro) {
      double dx = this.x - otro.x;
      double dy = this.y - otro.y;
      return Math.sqrt(dx * dx + dy * dy);
   }

   @Override
   public String toString() {
      return "(" + x + ", " + y + ")";
   }
}
