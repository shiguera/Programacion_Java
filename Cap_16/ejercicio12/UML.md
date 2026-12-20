# Diagrama UML — Sistema de monitorización de dispositivos de red (Ejercicio 16.12)

```mermaid
classDiagram
   class EstadoDispositivo {
      <<record>>
      -String direccionIp
      -boolean activo
      -LocalDateTime ultimaComprobacion
   }

   class MonitorDispositivos {
      -ConcurrentHashMap~String, EstadoDispositivo~ dispositivos
      -AtomicBoolean enEjecucion
      -Random random
      +MonitorDispositivos(direccionesIp List~String~)
      +iniciarComprobacion(poolVirtual ExecutorService, ip String) void
      +getEstadoActual() List~EstadoDispositivo~
      +contarActivos() long
      +contarInactivos() long
      +detener() void
   }

   class GeneradorInformes {
      -MonitorDispositivos monitor
      -int intervaloMs
      -AtomicBoolean enEjecucion
      +run() void
      +detener() void
   }
   GeneradorInformes --|> Thread

   class Main {
      +main(args String[]) void
   }

   MonitorDispositivos "1" o-- "*" EstadoDispositivo : gestiona
   GeneradorInformes ..> MonitorDispositivos : consulta (contarActivos/Inactivos)
   Main ..> MonitorDispositivos : crea y controla
   Main ..> GeneradorInformes : crea y controla
   Main ..> ExecutorService : crea pool de Virtual Threads
   MonitorDispositivos ..> ExecutorService : envía tareas de comprobación
```

## Decisiones de diseño

- **`EstadoDispositivo` como `record` inmutable**: cada comprobación crea una
  instancia nueva en lugar de mutar una existente. Esto permite que
  `ConcurrentHashMap` sea la única pieza de sincronización necesaria: sustituir
  una referencia con `put()` es atómico, así que nunca hay un estado a medio
  escribir visible para otro hilo.
- **`MonitorDispositivos` encapsula el estado compartido** (el mapa) y expone
  una interfaz de métodos claros (`iniciarComprobacion`, `getEstadoActual`,
  `contarActivos`, `contarInactivos`, `detener`); ningún otro código accede
  directamente al `ConcurrentHashMap`, siguiendo la buena práctica de
  encapsular el estado compartido en clases dedicadas (Apartado 16.6.4).
- **Un Virtual Thread por dispositivo** (`iniciarComprobacion` se llama una vez
  por IP y cada llamada envía una tarea al `ExecutorService` de Virtual
  Threads): cada comprobación pasa casi todo su tiempo en `Thread.sleep()`
  simulando E/S, el caso de uso ideal para Virtual Threads.
- **`GeneradorInformes` es un hilo de plataforma independiente** (no necesita
  ser un Virtual Thread: solo hay uno y no se multiplica por dispositivo), que
  extiende `Thread` en lugar de usar `Runnable` porque necesita su propio
  método público `detener()` además de `run()`.
- **Detención limpia con dos mecanismos combinados**: un `AtomicBoolean
  enEjecucion` que cada bucle consulta en cada iteración (se actualiza de
  forma visible entre hilos sin necesidad de `synchronized`) y una señal de
  interrupción (`Thread.interrupt()`) para despertar inmediatamente a un hilo
  que esté bloqueado en `Thread.sleep()`. Usar solo la bandera no bastaría,
  porque un hilo dormido no comprueba la bandera hasta que despierta por sí
  solo; usar solo la interrupción tampoco, porque `InterruptedException` se
  consume al lanzarse (ver Apartado 16.3.4) y un bucle que no esté
  durmiendo en ese instante no se enteraría sin consultar también
  `isInterrupted()`.
