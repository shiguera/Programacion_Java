import java.util.List;

public class Main {

   // Implementación tal como la da el enunciado, con el error intacto
   public static int maximo(List<Integer> lista) {
      int max = 0;
      for (int x : lista) {
         if (x > max) max = x;
      }
      return max;
   }

   public static void main(String[] args) {
      List<Integer> listaDelEnunciado = List.of(3, 1, 4, 1, 5, 9, 2, 6);
      System.out.println("maximo(" + listaDelEnunciado + ") = " + maximo(listaDelEnunciado));

      // Contraejemplo que SÍ revela el error: todos los valores son negativos
      List<Integer> todosNegativos = List.of(-3, -1, -4, -1, -5);
      System.out.println("maximo(" + todosNegativos + ") = " + maximo(todosNegativos)
         + "  <- incorrecto, el máximo real es -1");

      // Otro caso límite: lista vacía
      List<Integer> vacia = List.of();
      System.out.println("maximo(" + vacia + ") = " + maximo(vacia)
         + "  <- discutible: no hay máximo posible, pero no lanza ninguna excepción");
   }
}
