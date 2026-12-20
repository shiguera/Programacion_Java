public class Perro extends Animal {
   public String raza;
   private String microchip;

   public Perro(String nombre, int edad, String raza, String microchip) {
      super(nombre, edad);
      this.raza = raza;
      this.microchip = microchip;
   }
}
