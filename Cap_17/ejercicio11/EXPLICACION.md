# Ejercicio 17.11 — Inspección del historial Git (ejecutado realmente)

Todos los comandos de este ejercicio se ejecutaron de verdad sobre el
repositorio del Ejercicio 17.10 (`../ejercicio10/geometria-maven/`), que se
entrega con su propio directorio `.git/` para poder reproducirlos.

## 1. Historia de commits con identificador abreviado y mensaje

```
$ git log --oneline
7b05813 Añade areaTotal(List<Figura>) para sumar el área de una colección de figuras
0dda0a2 Proyecto inicial con jerarquía de figuras
```
Muestra cada commit en una sola línea: los siete primeros caracteres de su
hash (suficientes para identificarlo sin ambigüedad en un repositorio
pequeño) y su mensaje, del más reciente al más antiguo.

## 2. Cambios exactos introducidos en el último commit

```
$ git show HEAD
commit 7b05813f10dce80c0b953782d2e95b415c566307
Author: Santiago Higuera <santiago@example.com>
Date:   Sun Dec 20 14:33:19 2026 +0100

    Añade areaTotal(List<Figura>) para sumar el área de una colección de figuras

diff --git a/src/main/java/com/ejemplo/geometria/Figura.java b/src/main/java/com/ejemplo/geometria/Figura.java
index 5a632f5..783e456 100644
--- a/src/main/java/com/ejemplo/geometria/Figura.java
+++ b/src/main/java/com/ejemplo/geometria/Figura.java
@@ -1,11 +1,27 @@
 package com.ejemplo.geometria;
 
+import java.util.List;
+
 public abstract class Figura {
 
    public abstract double area();
 
    public abstract double perimetro();
 
+   /**
+    * Suma el área de todas las figuras de la lista. [...]
+    */
+   public static double areaTotal(List<Figura> figuras) {
+      total += figura.area();
+   }
+
    @Override
    public String toString() {
```
`git show HEAD` (o simplemente `git show`, que apunta a `HEAD` por
defecto) muestra los metadatos del commit (autor, fecha, mensaje) seguidos
del diff completo de los ficheros que modificó, con las líneas añadidas
marcadas con `+` y las eliminadas con `-`. El fragmento anterior está
abreviado para no repetir el método completo; la salida real se incluye sin
abreviar en el Ejercicio 17.10.

## 3. Ficheros modificados desde el último commit, sin preparar

Para poder mostrar un resultado real y no solo teórico, se modificó
`Circulo.java` añadiéndole un comentario Javadoc sin hacer `git add`:

```
$ git status
On branch main
Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
	modified:   src/main/java/com/ejemplo/geometria/Circulo.java

no changes added to commit (use "git add" and/or "git commit -a")
```
`git status` indica qué ficheros han cambiado respecto al último commit y
en qué área se encuentran: aquí, "Changes not staged for commit" significa
que el cambio está en el directorio de trabajo pero todavía no se ha
preparado con `git add`. Para ver el contenido exacto de ese cambio (no
solo qué fichero cambió), se usa:

```
$ git diff
diff --git a/src/main/java/com/ejemplo/geometria/Circulo.java b/src/main/java/com/ejemplo/geometria/Circulo.java
index f2426b7..04d73f6 100644
--- a/src/main/java/com/ejemplo/geometria/Circulo.java
+++ b/src/main/java/com/ejemplo/geometria/Circulo.java
@@ -1,5 +1,6 @@
 package com.ejemplo.geometria;
 
+/** Círculo definido por su centro y su radio. */
 public class Circulo extends Figura {
 
    private final Punto centro;
```
`git diff` (sin argumentos) compara el directorio de trabajo con el área de
preparación; como no se ha hecho `git add`, en la práctica compara el
directorio de trabajo con el último commit.

## 4. Comparar `Circulo.java` actual con el primer commit

```
$ git diff 0dda0a2 -- src/main/java/com/ejemplo/geometria/Circulo.java
diff --git a/src/main/java/com/ejemplo/geometria/Circulo.java b/src/main/java/com/ejemplo/geometria/Circulo.java
index f2426b7..04d73f6 100644
--- a/src/main/java/com/ejemplo/geometria/Circulo.java
+++ b/src/main/java/com/ejemplo/geometria/Circulo.java
@@ -1,5 +1,6 @@
 package com.ejemplo.geometria;
 
+/** Círculo definido por su centro y su radio. */
 public class Circulo extends Figura {
 
    private final Punto centro;
```
`git diff <commit> -- <fichero>` compara el estado actual de un fichero
concreto (en el directorio de trabajo, incluyendo cambios aún sin preparar)
con la versión que tenía en el commit indicado — aquí, el primer commit del
repositorio (`0dda0a2`, el hash abreviado obtenido de `git log --oneline
--reverse`). En este caso el único cambio es el comentario Javadoc añadido
en el paso anterior, ya que `Circulo.java` no se tocó en el commit de
`areaTotal()`.
