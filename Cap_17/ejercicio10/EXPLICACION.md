# Ejercicio 17.10 — Flujo de trabajo con Git (ejecutado realmente)

A diferencia de los demás ejercicios de este capítulo, Git no depende de
ningún repositorio remoto para este flujo: todos los comandos siguientes se
han ejecutado de verdad, en un repositorio real, dentro de la carpeta
`geometria-maven/` de este mismo ejercicio (incluye su propio directorio
`.git/`, así que se puede inspeccionar directamente con `git log` nada más
descomprimir la entrega).

Se partió de una copia del proyecto Maven del Ejercicio 17.9 (sin la rama
`feature/estadisticas`, que se crea aquí).

## 1. Inicializar el repositorio

```
$ git init
Initialized empty Git repository in .../geometria-maven/.git/
```

Este sandbox usa por defecto el nombre de rama `master`; se renombró a
`main` con `git branch -m main` para seguir la convención moderna que
describe el propio capítulo.

## 2. Crear el `.gitignore`

```
# Fichero .gitignore para un proyecto Java con Maven
target/
*.class
.classpath
.project
.settings/
```

## 3. Primer commit

```
$ git add .gitignore src pom.xml
$ git commit -m "Proyecto inicial con jerarquía de figuras"
[main (root-commit) 0dda0a2] Proyecto inicial con jerarquía de figuras
 7 files changed, 197 insertions(+)
 create mode 100644 .gitignore
 create mode 100644 pom.xml
 create mode 100644 src/main/java/com/ejemplo/geometria/Circulo.java
 create mode 100644 src/main/java/com/ejemplo/geometria/Figura.java
 create mode 100644 src/main/java/com/ejemplo/geometria/Punto.java
 create mode 100644 src/main/java/com/ejemplo/geometria/Rectangulo.java
 create mode 100644 src/test/java/com/ejemplo/geometria/FiguraTest.java
```

## 4. Crear la rama `feature/estadisticas`

```
$ git switch -c feature/estadisticas
Switched to a new branch 'feature/estadisticas'
```

## 5. Añadir `areaTotal(List<Figura>)`

Se añadió a `Figura.java` (ver el diff completo en el Ejercicio 17.11) un
método estático que suma el área de una lista de figuras aprovechando el
polimorfismo, sin necesitar saber de qué subclase concreta es cada una:

```java
public static double areaTotal(List<Figura> figuras) {
   double total = 0;
   for (Figura figura : figuras) {
      total += figura.area();
   }
   return total;
}
```

Verificado que compila correctamente antes de hacer el commit.

## 6. Commit del cambio

```
$ git add src/main/java/com/ejemplo/geometria/Figura.java
$ git commit -m "Añade areaTotal(List<Figura>) para sumar el área de una colección de figuras"
[feature/estadisticas 7b05813] Añade areaTotal(List<Figura>) para sumar el área de una colección de figuras
 1 file changed, 16 insertions(+)
```

## 7. Volver a `main` y fusionar

```
$ git switch main
Switched to branch 'main'

$ git merge feature/estadisticas
Updating 0dda0a2..7b05813
Fast-forward
 src/main/java/com/ejemplo/geometria/Figura.java | 16 ++++++++++++++++
 1 file changed, 16 insertions(+)
```

La fusión fue un *fast-forward* (sin commit de fusión propio) porque `main`
no había recibido ningún commit nuevo mientras se trabajaba en la rama: Git
simplemente mueve el puntero de `main` hasta el último commit de
`feature/estadisticas`, ya que la historia de `main` es un subconjunto
directo de la de la rama.

## Historia final

```
$ git log --oneline --graph --all
* 7b05813 Añade areaTotal(List<Figura>) para sumar el área de una colección de figuras
* 0dda0a2 Proyecto inicial con jerarquía de figuras
```
