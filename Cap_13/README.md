# Capítulo 13 — Genéricos: soluciones a los ejercicios propuestos

Cada ejercicio está en su propia carpeta `ejercicioN/`, con su propio
`Main.java` (y, en los ejercicios 5, 6, 7 y 10, su propia copia de
`Pila.java`, ya que cada carpeta se compila de forma independiente).
Todas las soluciones se han compilado y ejecutado utilizando JDK 21.

## Tabla resumen

| Ejercicio | Título | Clases principales | Carpeta |
|---|---|---|---|
| 13.1 | Primera clase genérica | `Pila<T>` | `ejercicio1/` |
| 13.2 | Clase genérica con dos parámetros | `Entrada<C, V>` | `ejercicio2/` |
| 13.3 | Método genérico | `Algoritmos` (`primero`, `ultimo`, `invertir`) | `ejercicio3/` |
| 13.4 | Método genérico con límite superior | `Algoritmos` (+ `maximo`) | `ejercicio4/` |
| 13.5 | Comodín sin acotar | `Pila<T>`, `imprimirPila(Pila<?>)` | `ejercicio5/` |
| 13.6 | Comodín acotado superiormente | `Pila<T>`, `sumarElementos(Pila<? extends Number>)` | `ejercicio6/` |
| 13.7 | Comodín acotado inferiormente | `Pila<T>`, `rellenarConCeros(Pila<? super Integer>)` | `ejercicio7/` |
| 13.8 | Interfaz genérica | `Transformador<E, S>`, `ConvertidorAMayusculas`, `ConvertidorAEntero`, `Cuadrado` | `ejercicio8/` |
| 13.9 | `Comparable` genérico | `Intervalo`, `Algoritmos.maximo()` | `ejercicio9/` |
| 13.10 | Borrado de tipos | `Pila<T>` (demostraciones comentadas) | `ejercicio10/` |
| 13.11 | Clase genérica completa | `Cola<T>` (array circular FIFO) | `ejercicio11/` |
| 13.12 | Diseño libre | `Cache<K, V>`, `Entrada<K, V>` | `ejercicio12/` |

## Requisitos de Java

Todo el capítulo usa sintaxis genérica disponible desde Java 5, con
el operador diamante (`<>`, Java 7+). El Ejercicio 13.10 usa además
`java.util.function.Supplier`, disponible desde Java 8. No se
requiere ninguna versión más moderna.

