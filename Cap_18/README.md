# Capítulo 18 — Introspección y reflexión: soluciones a los ejercicios propuestos

Cada ejercicio está en su propia carpeta `ejercicioN/`, con su propio
`Main.java` (y, cuando hace falta, clases auxiliares o anotaciones
propias). Todas las soluciones se han compilado y ejecutado en el entorno
JDK 21. Al no depender de ninguna biblioteca externa, este capítulo no
tiene ninguna limitación de red como la del Capítulo 17: todo se ha
verificado con `javac`/`java` normales.

## Tabla resumen

| Ejercicio | Título | Clases/mecanismos principales | Carpeta |
|---|---|---|---|
| 18.1 | Explorador de clases | `Class<?>`, `Field`, `Modifier` | `ejercicio1/` |
| 18.2 | Invocación por nombre | `getMethod()`, `invoke()` | `ejercicio2/` |
| 18.3 | Constructor dinámico | `Class.forName()`, `Constructor.newInstance()` | `ejercicio3/` |
| 18.4 | Copia superficial genérica | `getDeclaredFields()`, `setAccessible()` | `ejercicio4/` |
| 18.5 | Anotación `@Ignorar` | anotación en métodos, motor de ejecución | `ejercicio5/` |
| 18.6 | Anotación `@ValorPorDefecto` | anotación en campos `String` | `ejercicio6/` |
| 18.7 | Comparador genérico por campo | `Comparator` + `Field` + `Comparable` | `ejercicio7/` |
| 18.8 | Inspector de jerarquía | cadena de herencia, detección de overrides | `ejercicio8/` |
| 18.9 | Anotación `@Rango` | validación de campos `int`/`double` | `ejercicio9/` |
| 18.10 | Serialización a texto | formato estilo `record` | `ejercicio10/` |
| 18.11 | Motor de anotaciones con prioridad | `activo()`, orden, gestión de errores | `ejercicio11/` |
| 18.12 | `getFields()` vs `getDeclaredFields()` | jerarquía `Animal`/`Perro` | `ejercicio12/` |

## Requisitos de Java

Todos los ejercicios son compatibles con Java 8 o superior (`record`,
usado solo como punto de comparación en el Ejercicio 18.10, requiere Java
16 o superior). No se usa el sistema de módulos de Java 9 en ningún
ejercicio, así que `setAccessible(true)` funciona sin restricciones
adicionales en todos los casos.

