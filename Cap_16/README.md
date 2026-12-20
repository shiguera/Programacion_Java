# Capítulo 16 — Introducción a la concurrencia: soluciones a los ejercicios propuestos

Cada ejercicio está en su propia carpeta `ejercicioN/`, con su propio
`Main.java`. Todas las soluciones se han compilado y ejecutado en el
entorno JDK 21. El Ejercicio 16.10 reutiliza `quijote_parrafos.txt`, ya
creado como fixture en el Capítulo 12.

**Advertencia general sobre los resultados de concurrencia**: por su propia
naturaleza, los resultados de la mayoría de estos programas (orden de
intercalado, valores exactos de un contador sin sincronizar, qué sensor
falla en el Ejercicio 16.8, qué dispositivo aparece inactivo en el
Ejercicio 16.12...) son no deterministas y varían entre ejecuciones. Los
números concretos citados a continuación corresponden a una ejecución
particular en este entorno (2 núcleos de CPU) y se dan solo como evidencia
de que el programa se comporta como se espera, no como un resultado fijo
que deba reproducirse exactamente.

## Tabla resumen

| Ejercicio | Título | Clases principales | Carpeta |
|---|---|---|---|
| 16.1 | Primer hilo | `Runnable` con lambdas, `join()` | `ejercicio1/` |
| 16.2 | Ciclo de vida | `Thread.State`, `getState()` | `ejercicio2/` |
| 16.3 | Condición de carrera | `ContadorInseguro`, `ContadorSeguro` | `ejercicio3/` |
| 16.4 | Visibilidad con `volatile` | `PruebaSinVolatile`, `PruebaConVolatile` | `ejercicio4/` |
| 16.5 | `AtomicInteger` | `ContadorAtomico`, comparación de rendimiento | `ejercicio5/` |
| 16.6 | `ExecutorService` | simulador de descargas, pool fijo | `ejercicio6/` |
| 16.7 | `Callable` y `Future` | Fibonacci paralelo vs secuencial | `ejercicio7/` |
| 16.8 | `CompletableFuture` | `thenCombine`, `exceptionally` | `ejercicio8/` |
| 16.9 | Productor-consumidor | `BlockingQueue`, 3 consumidores | `ejercicio9/` |
| 16.10 | `ConcurrentHashMap` | análisis de frecuencias concurrente | `ejercicio10/` |
| 16.11 | Virtual Threads | `newVirtualThreadPerTaskExecutor` vs pools fijos | `ejercicio11/` |
| 16.12 | Diseño libre | `MonitorDispositivos`, `GeneradorInformes` | `ejercicio12/` |

## Requisitos de Java

Virtual Threads y `Executors.newVirtualThreadPerTaskExecutor()` requieren
Java 21 o superior (Ejercicios 16.11 y 16.12). `ExecutorService` como
`AutoCloseable` en `try`-with-resources requiere Java 19 o superior
(Ejercicio 16.11). El resto de ejercicios son compatibles con Java 8 o
superior (`record`, usado en el Ejercicio 16.12, requiere Java 16 o
superior).

