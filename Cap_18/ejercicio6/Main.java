import java.lang.reflect.Field;

public class Main {

   static void inicializar(Object obj) {
      for (Field campo : obj.getClass().getDeclaredFields()) {
         if (campo.getType() != String.class) continue;
         if (!campo.isAnnotationPresent(ValorPorDefecto.class)) continue;

         campo.setAccessible(true);
         try {
            if (campo.get(obj) == null) {
               String valorPorDefecto = campo.getAnnotation(ValorPorDefecto.class).valor();
               campo.set(obj, valorPorDefecto);
            }
         } catch (IllegalAccessException e) {
            System.out.println("Sin acceso al campo " + campo.getName());
         }
      }
   }

   static class Configuracion {
      @ValorPorDefecto(valor = "localhost")
      private String host;

      @ValorPorDefecto(valor = "8080")
      private String puerto = "9090"; // ya tiene valor: no se sobrescribe

      @ValorPorDefecto(valor = "UTF-8")
      private String codificacion;

      private String sinAnotar; // sin @ValorPorDefecto: se queda en null

      @Override
      public String toString() {
         return "Configuracion{host=" + host + ", puerto=" + puerto
            + ", codificacion=" + codificacion + ", sinAnotar=" + sinAnotar + "}";
      }
   }

   public static void main(String[] args) {
      Configuracion config = new Configuracion();
      System.out.println("Antes:   " + config);
      inicializar(config);
      System.out.println("Después: " + config);
   }
}
