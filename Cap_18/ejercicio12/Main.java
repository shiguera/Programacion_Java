import java.lang.reflect.Field;

public class Main {

   public static void main(String[] args) {
      Class<?> c = Perro.class;

      System.out.println("getFields() de Perro:");
      for (Field f : c.getFields()) {
         System.out.println("  " + f.getDeclaringClass().getSimpleName() + "." + f.getName());
      }
      // nombre  : público, heredado de Animal -> SÍ aparece (getFields()
      //           incluye los públicos heredados de superclases)
      // raza    : público, declarado en Perro -> SÍ aparece
      // edad    : privado, declarado en Animal -> NO aparece (getFields()
      //           solo devuelve miembros públicos)
      // microchip: privado, declarado en Perro -> NO aparece, por el mismo motivo

      System.out.println();
      System.out.println("getDeclaredFields() de Perro:");
      for (Field f : c.getDeclaredFields()) {
         System.out.println("  " + f.getName());
      }
      // raza      : declarado directamente en Perro -> SÍ aparece
      // microchip : declarado directamente en Perro -> SÍ aparece
      // nombre    : NO aparece, aunque sea público, porque getDeclaredFields()
      //             solo devuelve los campos DECLARADOS en la propia clase
      //             (Perro), sin incluir los heredados de Animal
      // edad      : NO aparece, por el mismo motivo (está declarado en
      //             Animal, no en Perro), independientemente de su visibilidad
   }
}
