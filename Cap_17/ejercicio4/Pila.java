import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

/**
 * Pila genérica sin límite de capacidad, apoyada en ArrayDeque (la
 * implementación recomendada por la propia documentación de Java para pilas,
 * en lugar de la antigua clase Stack). pop() y peek() lanzan
 * NoSuchElementException sobre una pila vacía, igual que el propio
 * ArrayDeque subyacente.
 */
public class Pila<T> {

   private final Deque<T> elementos = new ArrayDeque<>();

   public void push(T elemento) {
      elementos.push(elemento);
   }

   public T pop() {
      if (isEmpty()) {
         throw new NoSuchElementException("No se puede hacer pop() sobre una pila vacía");
      }
      return elementos.pop();
   }

   public T peek() {
      if (isEmpty()) {
         throw new NoSuchElementException("No se puede hacer peek() sobre una pila vacía");
      }
      return elementos.peek();
   }

   public boolean isEmpty() {
      return elementos.isEmpty();
   }

   public int size() {
      return elementos.size();
   }
}
