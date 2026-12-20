import org.junit.jupiter.api.*;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * Ejecutor mínimo por reflexión, compatible con las anotaciones y
 * aserciones de este stand-in local de JUnit 5 (ver README del
 * Capítulo 17 para la explicación completa de por qué existe esta clase
 * y por qué no cambia en nada el código de las pruebas, que usa
 * exactamente las mismas importaciones que la biblioteca real).
 *
 * Uso: java MiniJUnitRunner NombreClaseDePrueba [NombreClaseDePrueba2 ...]
 */
public class MiniJUnitRunner {

   public static void main(String[] args) throws Exception {
      int totalPasadas = 0, totalFallidas = 0, totalDesactivadas = 0;

      for (String nombreClase : args) {
         Class<?> clase = Class.forName(nombreClase);
         String tituloClase = displayNameDe(clase, clase.getSimpleName());
         System.out.println("== " + tituloClase + " ==");

         List<Method> metodosTest = new ArrayList<>();
         List<Method> antesDeCada = new ArrayList<>();
         List<Method> despuesDeCada = new ArrayList<>();
         List<Method> antesDeTodo = new ArrayList<>();
         List<Method> despuesDeTodo = new ArrayList<>();

         for (Method m : clase.getDeclaredMethods()) {
            m.setAccessible(true);
            if (m.isAnnotationPresent(Test.class)) metodosTest.add(m);
            if (m.isAnnotationPresent(BeforeEach.class)) antesDeCada.add(m);
            if (m.isAnnotationPresent(AfterEach.class)) despuesDeCada.add(m);
            if (m.isAnnotationPresent(BeforeAll.class)) antesDeTodo.add(m);
            if (m.isAnnotationPresent(AfterAll.class)) despuesDeTodo.add(m);
         }

         java.lang.reflect.Constructor<?> constructor = clase.getDeclaredConstructor();
         constructor.setAccessible(true);

         Object instanciaEstatica = constructor.newInstance();
         for (Method m : antesDeTodo) m.invoke(instanciaEstatica);

         for (Method metodoTest : metodosTest) {
            String nombrePrueba = displayNameDe(metodoTest, metodoTest.getName());

            if (metodoTest.isAnnotationPresent(Disabled.class)) {
               String razon = metodoTest.getAnnotation(Disabled.class).value();
               System.out.println("  [DESACTIVADA] " + nombrePrueba
                  + (razon.isEmpty() ? "" : " (" + razon + ")"));
               totalDesactivadas++;
               continue;
            }

            Object instancia = constructor.newInstance();
            try {
               for (Method m : antesDeCada) m.invoke(instancia);
               metodoTest.invoke(instancia);
               for (Method m : despuesDeCada) m.invoke(instancia);
               System.out.println("  [OK]   " + nombrePrueba);
               totalPasadas++;
            } catch (Exception e) {
               Throwable causa = e.getCause() != null ? e.getCause() : e;
               System.out.println("  [FAIL] " + nombrePrueba + " -> " + causa.getMessage());
               totalFallidas++;
            }
         }
         for (Method m : despuesDeTodo) m.invoke(instanciaEstatica);
      }

      System.out.println("---");
      System.out.println("Pasadas: " + totalPasadas + ", Fallidas: " + totalFallidas
         + ", Desactivadas: " + totalDesactivadas);
      if (totalFallidas > 0) System.exit(1);
   }

   private static String displayNameDe(java.lang.reflect.AnnotatedElement elemento, String porDefecto) {
      DisplayName anotacion = elemento.getAnnotation(DisplayName.class);
      return anotacion != null ? anotacion.value() : porDefecto;
   }
}
