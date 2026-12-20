import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;

public class Main {

   public static void main(String[] args) throws Exception {
      Class<?> clase = Suite.class;
      Suite instancia = new Suite();

      // Recoger los métodos anotados con @Ejecutable y activos, ordenados
      // por prioridad ascendente
      Method[] anotados = Arrays.stream(clase.getDeclaredMethods())
         .filter(m -> m.isAnnotationPresent(Ejecutable.class))
         .filter(m -> m.getAnnotation(Ejecutable.class).activo())
         .sorted(Comparator.comparingInt(
            m -> m.getAnnotation(Ejecutable.class).prioridad()))
         .toArray(Method[]::new);

      for (Method m : anotados) {
         Ejecutable anotacion = m.getAnnotation(Ejecutable.class);
         System.out.println("--- " + anotacion.descripcion()
            + " (prioridad " + anotacion.prioridad() + ") ---");
         try {
            m.invoke(instancia);
         } catch (InvocationTargetException e) {
            System.out.println("Error: el método \"" + m.getName()
               + "\" lanzó una excepción: " + e.getCause());
         } catch (IllegalAccessException e) {
            System.out.println("Error: sin acceso al método \"" + m.getName() + "\"");
         }
      }
   }
}
