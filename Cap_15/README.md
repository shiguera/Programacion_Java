# Capítulo 15 — Expresiones lambda y la API Stream: soluciones a los ejercicios propuestos

Cada ejercicio está en su propia carpeta `ejercicioN/`, con su propio
`Main.java`. Todas las soluciones se han compilado y ejecutado en
el entorno JDK 21. Los Ejercicios 15.5,
15.12 y 15.13 reutilizan ficheros de ejemplo (`quijote_parrafos.txt`,
`temperaturas.txt`) ya creados como fixtures en el Capítulo 12.

## Tabla resumen

| Ejercicio | Título | Clases principales | Carpeta |
|---|---|---|---|
| 15.1 | Primeras lambdas | `filter`/`map`/`sorted`/`forEach` | `ejercicio1/` |
| 15.2 | Referencias a métodos | `map`/`filter`/`collect` con referencias a métodos | `ejercicio2/` |
| 15.3 | Interfaces funcionales | `Predicate`, `Function`, `Consumer` | `ejercicio3/` |
| 15.4 | Composición de funciones | `Function.andThen()` | `ejercicio4/` |
| 15.5 | Operaciones intermedias | `flatMap`, `distinct`, `sorted`, `limit` | `ejercicio5/` |
| 15.6 | Operaciones terminales | `allMatch`/`anyMatch`/`reduce`/`findFirst` | `ejercicio6/` |
| 15.7 | `collect()` y `Collectors` | `record Alumno`, `groupingBy`, `joining` | `ejercicio7/` |
| 15.8 | `groupingBy()` con downstream | `counting`, `mapping`, `maxBy` | `ejercicio8/` |
| 15.9 | `Optional` | `buscarAlumno`, `orElse`/`orElseThrow` | `ejercicio9/` |
| 15.10 | Streams primitivos | `IntStream`, `DoubleSummaryStatistics` | `ejercicio10/` |
| 15.11 | Depuración con `peek()` | pipeline del 15.1 con trazas | `ejercicio11/` |
| 15.12 | Pipeline completo | `Files.lines()`, `record Ciudad`, `toMap()` | `ejercicio12/` |
| 15.13 | Diseño libre | `AnalizadorTexto` | `ejercicio13/` |

## Requisitos de Java

Expresiones lambda y referencias a métodos (Java 8+), `record`
(Java 16+), API Stream completa incluyendo `toList()` (Java 16+). No
se requiere ninguna versión más moderna.

