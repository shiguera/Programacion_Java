# Diagrama UML — Sistema de gestión de biblioteca (Ejercicio 14.13)

```mermaid
classDiagram
    class Libro {
        <<record>>
        -String isbn
        -String titulo
        -String autor
    }

    class Socio {
        <<record>>
        -int id
        -String nombre
    }

    class Biblioteca {
        -Set~Libro~ catalogo
        -Map~Integer, Socio~ socios
        -Map~String, Integer~ prestamos
        +registrarSocio(Socio socio) void
        +añadirLibro(Libro libro) void
        +prestar(String isbn, int idSocio) void
        +devolver(String isbn) void
        +listarPrestamosPorSocio(int idSocio) List~Libro~
        -buscarPorIsbn(String isbn) Libro
    }

    Biblioteca "1" o-- "*" Libro : catalogo
    Biblioteca "1" o-- "*" Socio : socios
    Biblioteca ..> Libro : prestamos (por ISBN)
    Biblioteca ..> Socio : prestamos (por id)
```

`Biblioteca` no hereda de `Libro` ni de `Socio`: los mantiene como
colecciones (agregación), y la relación de préstamo (`prestamos`) es
una asociación indirecta —por ISBN e id, no por referencia directa a
los objetos— representada aquí como dependencia.
