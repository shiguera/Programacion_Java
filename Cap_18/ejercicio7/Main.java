import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

   @SuppressWarnings({"unchecked", "rawtypes"})
   static Comparator<Object> porCampo(String nombreCampo) {
      return (a, b) -> {
         try {
            Field campoA = a.getClass().getDeclaredField(nombreCampo);
            Field campoB = b.getClass().getDeclaredField(nombreCampo);
            campoA.setAccessible(true);
            campoB.setAccessible(true);

            Comparable valorA = (Comparable) campoA.get(a);
            Comparable valorB = (Comparable) campoB.get(b);
            return valorA.compareTo(valorB);
         } catch (ReflectiveOperationException e) {
            throw new RuntimeException("No se pudo comparar por el campo \""
               + nombreCampo + "\": " + e.getMessage(), e);
         }
      };
   }

   static class Persona {
      String nombre;
      int edad;

      Persona(String nombre, int edad) {
         this.nombre = nombre;
         this.edad = edad;
      }

      @Override
      public String toString() {
         return nombre + "(" + edad + ")";
      }
   }

   public static void main(String[] args) {
      List<Persona> personas = new ArrayList<>(List.of(
         new Persona("Carlos", 35),
         new Persona("Ana", 28),
         new Persona("Berta", 42)
      ));

      personas.sort(porCampo("nombre"));
      System.out.println("Ordenadas por nombre: " + personas);

      personas.sort(porCampo("edad"));
      System.out.println("Ordenadas por edad:   " + personas);
   }
}
