# Ejercicio 17.7 — Explicación del `pom.xml` completado

- **`<properties>`**: ya estaba en el enunciado parcial, se mantiene sin
  cambios. Fija la versión de Java del compilador (`17`) y la codificación
  de los ficheros fuente (`UTF-8`), evitando las advertencias que Maven
  produce si no se especifican.

- **`<dependencies>`**: añade las dos bibliotecas externas pedidas.
  - `org.junit.jupiter:junit-jupiter:5.10.2` con `<scope>test</scope>`:
    JUnit 5 solo hace falta para compilar y ejecutar las pruebas de
    `src/test/java/`, nunca en el programa final, así que su scope es
    `test` (no se empaqueta en el JAR resultante, tal como explica la
    Tabla 17.3 del propio capítulo).
  - `com.google.code.gson:gson:2.11.0` sin `<scope>` explícito: al usarse
    desde el propio código de la aplicación (no solo desde las pruebas),
    necesita el scope por defecto `compile`, que la deja disponible tanto
    al compilar como al ejecutar el programa.

- **`<build><plugins>`**: declara `maven-surefire-plugin` en su versión
  `3.2.5`. Es el complemento que ejecuta las pruebas JUnit durante la fase
  `test` del ciclo de vida de Maven; se declara explícitamente con una
  versión reciente porque las versiones antiguas, instaladas por defecto en
  versiones antiguas de Maven, solo ejecutan JUnit 4 de forma nativa y
  necesitan una versión más moderna para reconocer JUnit 5 (JUnit Jupiter).

Nota: no se ha podido ejecutar `mvn test` con este `pom.xml` en este
entorno de trabajo porque no tiene acceso de red al repositorio central de
Maven (`repo.maven.apache.org`); se ha verificado en su lugar que el XML es
válido y que `mvn validate` lo acepta sin errores. Véase el README del
capítulo para más detalle sobre esta limitación y cómo se ha compensado en
el resto de ejercicios.
