import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Main {

   static void ejecutarTodosExceptoIgnorados(Object objeto) {
      for (Method metodo : objeto.getClass().getMethods()) {
         // Solo métodos públicos sin parámetros (getMethods() ya solo
         // devuelve públicos, incluidos los heredados de Object: hay que
         // excluir esos también para no invocar toString()/hashCode()/etc.)
         if (metodo.getParameterCount() != 0) continue;
         if (metodo.getDeclaringClass() == Object.class) continue;
         if (metodo.isAnnotationPresent(Ignorar.class)) {
            System.out.println("(omitido: " + metodo.getName() + "())");
            continue;
         }
         try {
            metodo.invoke(objeto);
         } catch (InvocationTargetException e) {
            System.out.println("Error en " + metodo.getName() + "(): " + e.getCause());
         } catch (IllegalAccessException e) {
            System.out.println("Sin acceso a " + metodo.getName() + "()");
         }
      }
   }

   static class Suite {
      public void primero() {
         System.out.println("Ejecutando primero()");
      }

      @Ignorar
      public void segundo() {
         System.out.println("Ejecutando segundo() -- esto NO debería imprimirse");
      }

      public void tercero() {
         System.out.println("Ejecutando tercero()");
      }
   }

   public static void main(String[] args) {
      ejecutarTodosExceptoIgnorados(new Suite());
   }
}
