import java.util.Objects;

public class Rectangulo {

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

   public double area() {
      return base * altura;
   }

   public double perimetro() {
      return 2 * (base + altura);
   }

   public double getBase() {
      return base;
   }

   public double getAltura() {
      return altura;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) return true;
      if (!(o instanceof Rectangulo otro)) return false;
      return Double.compare(base, otro.base) == 0 && Double.compare(altura, otro.altura) == 0;
   }

   @Override
   public int hashCode() {
      return Objects.hash(base, altura);
   }

   @Override
   public String toString() {
      return "Rectangulo[base=" + base + ", altura=" + altura + "]";
   }
}
