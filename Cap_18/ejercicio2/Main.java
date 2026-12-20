import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Main {

   static void invocar(Object obj, String nombreMetodo) {
      try {
         Method metodo = obj.getClass().getMethod(nombreMetodo);
         Object resultado = metodo.invoke(obj);
         System.out.println(obj.getClass().getSimpleName() + "." + nombreMetodo
            + "() -> " + resultado);
      } catch (NoSuchMethodException e) {
         System.out.println("Error: " + obj.getClass().getSimpleName()
            + " no tiene un método público sin parámetros llamado \"" + nombreMetodo + "\"");
      } catch (InvocationTargetException e) {
         System.out.println("Error: el método lanzó una excepción: " + e.getCause());
      } catch (IllegalAccessException e) {
         System.out.println("Error: sin acceso al método \"" + nombreMetodo + "\"");
      }
   }

   public static void main(String[] args) {
      invocar("hola mundo", "toString");
      invocar("hola mundo", "hashCode");
      invocar(42, "toString");
      invocar(java.util.List.of(1, 2, 3), "toString");

      // Método que no existe: debe imprimir el mensaje de error, sin lanzar excepción
      invocar("hola mundo", "metodoQueNoExiste");

      // Método privado: getMethod() solo busca públicos, así que también
      // debe tratarse como "no existe" desde el punto de vista de invocar()
      invocar(new ConContadorPrivado(), "calcular");
   }

   static class ConContadorPrivado {
      private int calcular() {
         return 99;
      }
   }
}
