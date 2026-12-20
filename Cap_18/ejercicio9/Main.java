import java.lang.reflect.Field;

public class Main {

   static void validar(Object obj) {
      for (Field campo : obj.getClass().getDeclaredFields()) {
         if (!campo.isAnnotationPresent(Rango.class)) continue;

         Class<?> tipo = campo.getType();
         if (tipo != int.class && tipo != double.class) {
            System.out.println("Aviso: @Rango en \"" + campo.getName()
               + "\" se ignora (tipo " + tipo.getSimpleName() + " no soportado)");
            continue;
         }

         Rango rango = campo.getAnnotation(Rango.class);
         campo.setAccessible(true);
         try {
            double valor = ((Number) campo.get(obj)).doubleValue();
            if (valor < rango.min() || valor > rango.max()) {
               System.out.println("Advertencia: el campo \"" + campo.getName()
                  + "\" vale " + valor + ", fuera del rango [" + rango.min()
                  + ", " + rango.max() + "]");
            }
         } catch (IllegalAccessException e) {
            System.out.println("Sin acceso al campo " + campo.getName());
         }
      }
   }

   static class Sensor {
      @Rango(min = 0, max = 100)
      private int bateria = 120; // fuera de rango: debe avisar

      @Rango(min = -20, max = 50)
      private double temperatura = 23.5; // dentro de rango: no debe avisar

      @Rango // usa los valores por defecto: min=0, max=100
      private int humedad = -5; // fuera de rango: debe avisar

      private String nombre = "sensor-1"; // sin @Rango: se ignora
   }

   public static void main(String[] args) {
      validar(new Sensor());
   }
}
