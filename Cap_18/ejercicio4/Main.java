import java.lang.reflect.Field;

public class Main {

   @SuppressWarnings("unchecked")
   static <T> T copiar(T origen) {
      try {
         Class<?> clase = origen.getClass();
         Object copia = clase.getDeclaredConstructor().newInstance();

         for (Field campo : clase.getDeclaredFields()) {
            campo.setAccessible(true); // necesario para los campos privados
            Object valor = campo.get(origen);
            campo.set(copia, valor);
         }
         return (T) copia;
      } catch (ReflectiveOperationException e) {
         throw new RuntimeException("No se pudo copiar el objeto: " + e.getMessage(), e);
      }
   }

   static class Persona {
      private String nombre;
      private int edad;
      public double altura;
      boolean activo;

      Persona(String nombre, int edad, double altura, boolean activo) {
         this.nombre = nombre;
         this.edad = edad;
         this.altura = altura;
         this.activo = activo;
      }

      // Necesario para que copiar() pueda invocar un constructor sin
      // parámetros; se documenta como limitación de este diseño en el README.
      Persona() {
      }

      @Override
      public String toString() {
         return "Persona{nombre=" + nombre + ", edad=" + edad
            + ", altura=" + altura + ", activo=" + activo + "}";
      }
   }

   public static void main(String[] args) {
      Persona original = new Persona("Ana", 30, 1.68, true);
      Persona copia = copiar(original);

      System.out.println("Original: " + original);
      System.out.println("Copia:    " + copia);
      System.out.println("¿Misma instancia?: " + (original == copia));

      // Verificamos que es una copia independiente: modificar la copia no
      // afecta al original.
      copia.nombre = "Berta";
      System.out.println("Tras modificar la copia:");
      System.out.println("Original: " + original);
      System.out.println("Copia:    " + copia);
   }
}
