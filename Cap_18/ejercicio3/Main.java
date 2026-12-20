import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class Main {

   static Object crearInstancia(String nombreCompletoClase) {
      try {
         Class<?> clase = Class.forName(nombreCompletoClase);
         Constructor<?> constructor = clase.getConstructor();
         return constructor.newInstance();
      } catch (ClassNotFoundException e) {
         System.out.println("Error: no existe ninguna clase llamada \""
            + nombreCompletoClase + "\"");
      } catch (NoSuchMethodException e) {
         System.out.println("Error: " + nombreCompletoClase
            + " no tiene un constructor público sin parámetros");
      } catch (InvocationTargetException e) {
         System.out.println("Error: el constructor lanzó una excepción: " + e.getCause());
      } catch (InstantiationException e) {
         System.out.println("Error: " + nombreCompletoClase + " es abstracta, no se puede instanciar");
      } catch (IllegalAccessException e) {
         System.out.println("Error: sin acceso al constructor de " + nombreCompletoClase);
      }
      return null;
   }

   public static void main(String[] args) {
      Object sb = crearInstancia("java.lang.StringBuilder");
      System.out.println("Creado: " + sb + " (clase: "
         + (sb != null ? sb.getClass().getSimpleName() : "null") + ")");

      Object lista = crearInstancia("java.util.ArrayList");
      System.out.println("Creado: " + lista + " (clase: "
         + (lista != null ? lista.getClass().getSimpleName() : "null") + ")");

      // Clase inexistente
      crearInstancia("com.ejemplo.ClaseQueNoExiste");

      // Clase sin constructor sin parámetros
      crearInstancia("java.lang.Integer");

      // Clase abstracta con constructor público sin parámetros: getConstructor()
      // sí lo encuentra (es público), pero newInstance() falla con
      // InstantiationException porque no se puede instanciar un tipo abstracto
      crearInstancia("Main$Abstracta");
   }

   public abstract static class Abstracta {
      public Abstracta() {
      }
   }
}
