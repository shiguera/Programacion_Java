# Capítulo 17 — Herramientas de desarrollo: soluciones a los ejercicios propuestos

Este capítulo es distinto de los anteriores: en lugar de algoritmos, trata
sobre pruebas (JUnit 5), depuración, JARs, Maven y Git. Varios ejercicios no
son código Java en sentido estricto, sino explicaciones escritas o
secuencias de comandos; se entregan como ficheros `EXPLICACION.md` dentro de
su carpeta.

## ⚠️ Aviso importante: JUnit 5 sin acceso a Internet

Para poder **compilar y ejecutar de verdad** todas las pruebas de este
capítulo, he construido un pequeño **stand-in local de JUnit 5**
(`libs-dev-minijunit/`): un conjunto de clases con las **mismas
anotaciones, los mismos imports y las mismas firmas de método** que la
biblioteca real (`@Test`, `@BeforeEach`, `assertEquals(double, double,
double)`, `assertThrows(Class, Executable)`, etc.), más un pequeño
ejecutor por reflexión (`MiniJUnitRunner`) que descubre los métodos `@Test`
de una clase y los ejecuta.

**Esto no cambia en nada el código Java de las pruebas.** Cada clase
`*Test.java` de este capítulo usa exactamente `import
org.junit.jupiter.api.Test;`, `import static
org.junit.jupiter.api.Assertions.*;`, etc., igual que si JUnit 5 real
estuviera en el classpath. En Eclipse (añadiendo la biblioteca JUnit 5 real,
como explica el Apartado 17.1.5) o en un entorno con acceso a Internet (con
Maven o Gradle), estas mismas pruebas se ejecutarían sin modificar ni una
línea.

Para compilar y ejecutar cualquier prueba de este capítulo en este mismo
entorno:
```
javac -cp ../libs-dev-minijunit/minijunit-local.jar -d . *.java
java  -cp .:../libs-dev-minijunit/minijunit-local.jar MiniJUnitRunner NombreDeLaClaseTest
```

## Tabla resumen

| Ejercicio | Título | Contenido principal | Carpeta |
|---|---|---|---|
| 17.1 | Pruebas de `Rectangulo` | `Rectangulo` + `RectanguloTest` | `ejercicio1/` |
| 17.2 | Pruebas de `Punto` | `Punto` + `PuntoTest` (`assertAll`) | `ejercicio2/` |
| 17.3 | Pruebas de excepciones | `CuentaBancaria` + `CuentaBancariaTest` | `ejercicio3/` |
| 17.4 | Ciclo de vida de las pruebas | `Pila<T>` + `PilaTest` (`@BeforeEach`/`@AfterEach`/`@Disabled`) | `ejercicio4/` |
| 17.5 | Jerarquía de figuras | `Figura`/`Circulo`/`Rectangulo`/`Punto` + `FiguraTest` (streams) | `ejercicio5/` |
| 17.6 | Casos límite | `Pila<T>` de capacidad fija (Cap. 13) + pruebas de casos límite | `ejercicio6/` |
| 17.7 | Configuración de Maven | `pom.xml` completado + explicación | `ejercicio7/` |
| 17.8 | Ciclo de vida de Maven | Explicación de `mvn clean package` | `ejercicio8/` |
| 17.9 | Proyecto Maven completo | `geometria-maven/` (estructura Maven completa) | `ejercicio9/` |
| 17.10 | Flujo de trabajo con Git | Repositorio Git real con historia y ramas | `ejercicio10/` |
| 17.11 | Inspección del historial Git | Comandos de inspección ejecutados de verdad | `ejercicio11/` |
| 17.12 | Depuración de un error | Análisis + demostración del bug de `maximo()` | `ejercicio12/` |

## Requisitos de Java

Java 17 o superior para los ejemplos de `pom.xml` (Ejercicios 17.7 y 17.9,
que fijan `maven.compiler.release` a 17). El resto de ejercicios son
compatibles con Java 8 o superior.

