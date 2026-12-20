# Ejercicio 17.12 — Depuración de `maximo()`

## Resultado para `[3, 1, 4, 1, 5, 9, 2, 6]`

**`maximo([3, 1, 4, 1, 5, 9, 2, 6])` devuelve `9`, el resultado correcto.**

Esto es precisamente lo que hace interesante al ejercicio: el método tiene
un error de diseño (inicializar `max` a `0` en lugar de al primer elemento
de la lista), pero ese error **no se manifiesta con esta lista concreta**,
porque todos sus valores son positivos y mayores que `0`. El bucle compara
cada elemento con `max` y, como el mayor de todos (`9`) es efectivamente
mayor que `0`, el resultado final es correcto por pura coincidencia de los
datos de prueba, no porque el algoritmo sea correcto en general.

Se ha verificado ejecutando el código (ver `Main.java`): con un contraejemplo
de solo valores negativos, `maximo([-3, -1, -4, -1, -5])` devuelve `0`, que
no es ni siquiera uno de los valores de la lista, en lugar del máximo real,
`-1`. Con una lista vacía, devuelve `0` sin lanzar ninguna excepción, lo
cual es también discutible: no existe ningún máximo posible de una lista
vacía, y un valor centinela silencioso oculta ese caso en lugar de
señalarlo.

## Cómo se localizaría con el depurador de Eclipse

1. **Punto de interrupción**: se colocaría un punto de interrupción
   (doble clic en el margen izquierdo) en la línea `if (x > max) max = x;`,
   dentro del bucle. Es el punto donde ocurre la decisión relevante en cada
   iteración.

2. **Primera ejecución de depuración**: *Run → Debug As → Java
   Application* sobre una clase que llame a `maximo()` con la lista
   problemática, por ejemplo `List.of(-3, -1, -4, -1, -5)` (el contraejemplo
   que sí revela el error; con la lista del enunciado el programa nunca
   "parecería" fallar, así que depurar con esos datos no mostraría nada
   anómalo).

3. **Inspección de variables**: con el programa detenido en el punto de
   interrupción, la vista *Variables* mostraría en todo momento los valores
   de `x` y de `max`. Ya en la primera iteración se observaría el síntoma:
   `x` vale `-3`, pero `max` vale `0` desde el principio, *antes* de haber
   mirado ningún elemento real de la lista. Un valor inicial de `max` que no
   proviene de ningún elemento de la propia lista es la señal de alerta.

4. **Step Over (F6) repetido**: avanzando iteración a iteración con *Step
   Over*, se comprobaría que la condición `x > max` nunca se cumple en
   ninguna vuelta del bucle (todos los `x` son negativos y `max` sigue
   siendo `0`), así que `max` nunca se actualiza. Esto confirma que el
   problema no está en la comparación en sí (`>` es correcto), sino en el
   **valor con el que se inicializa `max` antes de entrar al bucle**.

5. **Expressions**: se podría añadir en la vista *Expressions* la expresión
   `lista.get(0)` para comparar visualmente, en cualquier momento de la
   depuración, el primer elemento real de la lista con el valor inicial de
   `max`, haciendo aún más evidente que `0` es un valor arbitrario que no
   tiene relación con los datos de entrada.

6. **Conclusión y corrección**: el error es inicializar `max` con una
   constante (`0`) en lugar de con el primer elemento de la lista (o
   lanzar una excepción explícita si la lista está vacía). La corrección
   natural sería:
   ```java
   public static int maximo(List<Integer> lista) {
      if (lista.isEmpty()) {
         throw new IllegalArgumentException("La lista no puede estar vacía");
      }
      int max = lista.get(0);
      for (int x : lista) {
         if (x > max) max = x;
      }
      return max;
   }
   ```
