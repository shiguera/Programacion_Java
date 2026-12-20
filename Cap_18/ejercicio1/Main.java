import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

public class Main {

   static void explorar(Class<?> c) {
      System.out.println("=== " + c.getSimpleName() + " ===");

      Class<?> superclase = c.getSuperclass();
      System.out.println("Superclase: "
         + (superclase != null ? superclase.getSimpleName() : "(ninguna)"));

      System.out.print("Interfaces: ");
      Class<?>[] interfaces = c.getInterfaces();
      if (interfaces.length == 0) {
         System.out.println("(ninguna)");
      } else {
         StringBuilder nombres = new StringBuilder();
         for (int i = 0; i < interfaces.length; i++) {
            if (i > 0) nombres.append(", ");
            nombres.append(interfaces[i].getSimpleName());
         }
         System.out.println(nombres);
      }

      System.out.println("Campos declarados:");
      Field[] campos = c.getDeclaredFields();
      if (campos.length == 0) {
         System.out.println("  (ninguno)");
      }
      for (Field f : campos) {
         System.out.println("  " + f.getName() + " : " + f.getType().getSimpleName()
            + " [" + Modifier.toString(f.getModifiers()) + "]");
      }
   }

   // Clase propia de prueba, con campos de varias visibilidades
   static class Empleado {
      public String nombre;
      private double salario;
      protected String departamento;
      static final int MAX_VACACIONES = 30;
   }

   public static void main(String[] args) {
      explorar(ArrayList.class);
      System.out.println();
      explorar(Empleado.class);
   }
}
