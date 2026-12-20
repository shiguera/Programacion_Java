import java.lang.reflect.Field;

public class Main {

   static String serializar(Object obj) {
      Class<?> clase = obj.getClass();
      StringBuilder sb = new StringBuilder(clase.getSimpleName()).append("{");

      Field[] campos = clase.getDeclaredFields();
      for (int i = 0; i < campos.length; i++) {
         Field campo = campos[i];
         campo.setAccessible(true);
         if (i > 0) sb.append(", ");
         try {
            sb.append(campo.getName()).append("=").append(campo.get(obj));
         } catch (IllegalAccessException e) {
            sb.append(campo.getName()).append("=<sin acceso>");
         }
      }
      return sb.append("}").toString();
   }

   static class Punto {
      private final double x;
      private final double y;

      Punto(double x, double y) {
         this.x = x;
         this.y = y;
      }
   }

   static class Libro {
      private String titulo;
      private int paginas;
      private boolean disponible;

      Libro(String titulo, int paginas, boolean disponible) {
         this.titulo = titulo;
         this.paginas = paginas;
         this.disponible = disponible;
      }
   }

   // record real, para comparar el formato producido
   record PuntoRecord(double x, double y) {}

   public static void main(String[] args) {
      Punto p = new Punto(3.0, 4.0);
      System.out.println("serializar(Punto):      " + serializar(p));
      System.out.println("Punto record.toString(): " + new PuntoRecord(3.0, 4.0));

      Libro libro = new Libro("El Quijote", 863, true);
      System.out.println("serializar(Libro):      " + serializar(libro));
   }
}
