# Ejercicio 17.8 — Qué hace `mvn clean package`

Supuesto: un proyecto Maven estándar con pruebas JUnit 5 en
`src/test/java/` y una dependencia externa de scope `compile` (como el
`gson` del Ejercicio 17.7).

1. **`clean` elimina el directorio `target/`** si existe, con todo su
   contenido (`target/classes/`, `target/test-classes/`,
   `target/surefire-reports/` y cualquier JAR generado en una construcción
   anterior). Esto garantiza que la construcción parte desde cero y no deja
   restos de una compilación previa que pudieran enmascarar un error.

2. Como `package` encadena implícitamente todas las fases anteriores del
   ciclo de vida, Maven ejecuta en orden:

   - **`validate`**: comprueba que el `pom.xml` es correcto y que la
     información del proyecto está completa.
   - **`compile`**: compila el código de `src/main/java/` y deposita los
     `.class` resultantes en `target/classes/`. Si el proyecto depende de
     una biblioteca externa con scope `compile` (como `gson`), Maven la
     descarga primero a la caché local (`~/.m2/repository/`) si no la tiene
     ya, y la añade al classpath de compilación.
   - **`test-compile`**: compila el código de `src/test/java/` (las clases
     `*Test`) a `target/test-classes/`, usando además las dependencias con
     scope `test` (JUnit 5).
   - **`test`**: el complemento `maven-surefire-plugin` ejecuta todas las
     clases de prueba y genera un informe por cada una en
     `target/surefire-reports/`.
     - **Si todas las pruebas pasan**, la construcción continúa.
     - **Si alguna prueba falla**, Maven **detiene inmediatamente** el
       proceso en esta fase, nunca llega a `package`, y termina con un
       mensaje de `BUILD FAILURE` indicando qué prueba falló y por qué. El
       JAR no se genera.
   - **`package`**: solo si todas las pruebas han pasado, Maven empaqueta
     el contenido de `target/classes/` (sin incluir `target/test-classes/`
     ni las dependencias de scope `test`) en un fichero JAR dentro de
     `target/`, con el nombre `<artifactId>-<version>.jar` tomado del
     `pom.xml` (por ejemplo, `mi-proyecto-1.0-SNAPSHOT.jar`).

3. **Al finalizar con éxito**, `target/` contiene al menos: `classes/` (los
   `.class` del código principal), `test-classes/` (los `.class` de las
   pruebas), `surefire-reports/` (un informe `.txt` y `.xml` por cada clase
   de prueba ejecutada) y el JAR resultante en la raíz de `target/`.

4. **Ejecución del JAR resultante desde el terminal**: si el `pom.xml` no
   declara ningún complemento adicional para generar un JAR ejecutable (como
   `maven-assembly-plugin` o `maven-shade-plugin` con una clase principal),
   el JAR producido por `package` es un JAR de biblioteca sin
   `Main-Class`, y haría falta añadirlo al classpath de un `java -cp`
   manual junto con sus dependencias:
   ```
   java -cp target/mi-proyecto-1.0-SNAPSHOT.jar:ruta/a/gson.jar com.ejemplo.Main
   ```
   Si en cambio el `pom.xml` configurara el manifiesto con `Main-Class` (por
   ejemplo, mediante `maven-jar-plugin` con una sección
   `<manifest><mainClass>`), el JAR podría lanzarse directamente con:
   ```
   java -jar target/mi-proyecto-1.0-SNAPSHOT.jar
   ```
   aunque en ese caso las dependencias externas (como `gson`) seguirían sin
   estar incluidas dentro del JAR a menos que se use además un complemento
   que las empaquete todas juntas (un "JAR gordo" o *fat JAR*), como
   `maven-shade-plugin`.
