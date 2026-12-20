import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class Main {

   static void inspeccionarJerarquia(Class<?> c) {
      Class<?> actual = c;
      while (actual != null) {
         System.out.println(actual.getName());

         Class<?> superclase = actual.getSuperclass();
         if (superclase != null) {
            List<String> sobreescritos = metodosQueSobreescriben(actual, superclase);
            if (!sobreescritos.isEmpty()) {
               System.out.println("  Sobreescribe de " + superclase.getSimpleName() + ": "
                  + String.join(", ", sobreescritos));
            }
         }
         actual = superclase;
      }
   }

   /**
    * Métodos declarados en "clase" que tienen el mismo nombre y los mismos
    * tipos de parámetros que algún método de "superclase" (o de cualquiera
    * de sus propias superclases, ya que un método puede sobreescribir uno
    * heredado varios niveles más arriba).
    */
   private static List<String> metodosQueSobreescriben(Class<?> clase, Class<?> superclase) {
      List<String> resultado = new ArrayList<>();
      for (Method propio : clase.getDeclaredMethods()) {
         if (tieneMetodoEquivalente(superclase, propio)) {
            resultado.add(firma(propio));
         }
      }
      return resultado;
   }

   private static boolean tieneMetodoEquivalente(Class<?> clase, Method buscado) {
      try {
         clase.getMethod(buscado.getName(), buscado.getParameterTypes());
         return true;
      } catch (NoSuchMethodException e) {
         // getMethod() solo encuentra públicos; probamos también con los
         // declarados en esta clase y en sus superclases, por si el método
         // sobreescrito no es público.
         for (Class<?> actual = clase; actual != null; actual = actual.getSuperclass()) {
            try {
               actual.getDeclaredMethod(buscado.getName(), buscado.getParameterTypes());
               return true;
            } catch (NoSuchMethodException ignorada) {
               // seguir subiendo
            }
         }
         return false;
      }
   }

   private static String firma(Method m) {
      StringBuilder sb = new StringBuilder(m.getName()).append("(");
      Class<?>[] params = m.getParameterTypes();
      for (int i = 0; i < params.length; i++) {
         if (i > 0) sb.append(", ");
         sb.append(params[i].getSimpleName());
      }
      return sb.append(")").toString();
   }

   public static void main(String[] args) {
      inspeccionarJerarquia(java.util.ArrayList.class);
   }
}
