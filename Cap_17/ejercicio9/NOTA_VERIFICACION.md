# Ejercicio 17.9 — Nota sobre la verificación de `mvn test`

Este entorno de trabajo no tiene acceso de red al repositorio central de
Maven (`repo.maven.apache.org`), así que `mvn test` no puede descargar
`junit-jupiter` ni `maven-surefire-plugin` y falla con un error de
resolución de dependencias (`Cannot access central ... in offline mode`).

Para verificar que el proyecto es correcto, se ha simulado manualmente lo
que `mvn test` haría internamente, usando el stub local de JUnit 5 descrito
en el README del capítulo (compatible en imports y firmas con la biblioteca
real):

```
javac -d target/classes src/main/java/com/ejemplo/geometria/*.java
javac -cp target/classes:<stub-junit5> -d target/test-classes src/test/java/com/ejemplo/geometria/*.java
java  -cp target/classes:target/test-classes:<stub-junit5> MiniJUnitRunner com.ejemplo.geometria.FiguraTest
```

Resultado: las 3 pruebas de `FiguraTest` pasan. El `pom.xml` entregado usa
JUnit 5 real sin ninguna modificación: en un entorno con acceso a Internet
(o en Eclipse con M2Eclipse), `mvn test` funcionaría sin cambios en el
código.
