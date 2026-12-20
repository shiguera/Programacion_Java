# Capítulo 14 — El framework de colecciones: soluciones a los ejercicios propuestos

Cada ejercicio está en su propia carpeta `ejercicioN/`, con su propio
`Main.java`. Todas las soluciones se han compilado y ejecutado en
este entorno JDK 21. El Ejercicio 14.5
reutiliza como dato de entrada el fichero `quijote_parrafos.txt`
del ejemplo en el Capítulo 12.

## Tabla resumen

| Ejercicio | Título | Clases principales | Carpeta |
|---|---|---|---|
| 14.1 | Primera colección | `ArrayList`, `HashSet`, `Collections.sort()` | `ejercicio1/` |
| 14.2 | Operaciones con listas | `ListIterator`, eliminación de duplicados | `ejercicio2/` |
| 14.3 | Conjuntos y teoría de conjuntos | `HashSet`, `addAll`/`retainAll`/`removeAll` | `ejercicio3/` |
| 14.4 | `equals()`/`hashCode()` en conjuntos | `Producto`, `HashSet<Producto>` | `ejercicio4/` |
| 14.5 | Frecuencia de palabras | `HashMap<String, Integer>` | `ejercicio5/` |
| 14.6 | Mapa de agrupación | `record Trabajador`, `Map<String, List<Trabajador>>` | `ejercicio6/` |
| 14.7 | Recorrido de mapas | `entrySet()` vs `keySet()` | `ejercicio7/` |
| 14.8 | Cola de tareas | `ArrayDeque<String>` (menú de consola) | `ejercicio8/` |
| 14.9 | Cola con prioridad | `record Tarea implements Comparable`, `PriorityQueue` | `ejercicio9/` |
| 14.10 | Colecciones inmutables | `Catalogo`, `unmodifiableList()` vs `List.copyOf()` | `ejercicio10/` |
| 14.11 | `record` en colecciones | `record Punto`, `record Segmento`, `Set`, `Map` | `ejercicio11/` |
| 14.12 | `EnumSet` y `EnumMap` | `DiaSemana`, `Turno`, `EnumMap<DiaSemana, EnumSet<Turno>>` | `ejercicio12/` |
| 14.13 | Diseño libre | `Libro`, `Socio`, `Biblioteca` (+ `UML.md`) | `ejercicio13/` |

## Requisitos de Java

Se usan `record` (Java 16+), `switch` con sintaxis de flecha en el
menú del Ejercicio 14.8 (Java 14+) y los métodos de colecciones
inmutables de Java 9 (`List.of()`, `Set.of()`, `List.copyOf()`). No
se usan expresiones lambda ni la API Stream, reservadas
deliberadamente para el capítulo siguiente.

