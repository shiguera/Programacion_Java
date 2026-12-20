/**
 * Jerarquía mínima de figuras geométricas para ilustrar el polimorfismo en
 * las pruebas JUnit de este ejercicio (distinta de la jerarquía completa del
 * Capítulo de polimorfismo del libro, igual que la Circulo usada en el
 * propio Apartado 17.2 de este capítulo).
 */
public abstract class Figura {

   public abstract double area();

   public abstract double perimetro();

   @Override
   public String toString() {
      return getClass().getSimpleName() + "[área=" + area() + ", perímetro=" + perimetro() + "]";
   }
}
