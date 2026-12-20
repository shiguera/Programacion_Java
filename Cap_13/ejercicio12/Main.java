public class Main {
    public static void main(String[] args) {
        System.out.println("--- Cache<String, Integer> (capacidad 3) ---");
        Cache<String, Integer> cache = new Cache<>(3);
        cache.guardar("uno", 1);
        cache.guardar("dos", 2);
        cache.guardar("tres", 3);
        System.out.println("Estado: " + cache); // {uno -> 1, dos -> 2, tres -> 3}

        System.out.println("¿Contiene 'dos'? " + cache.contiene("dos")); // true
        System.out.println("Obtener 'tres': " + cache.obtener("tres"));  // 3
        System.out.println("Obtener 'cuatro': " + cache.obtener("cuatro")); // null

        cache.guardar("cuatro", 4); // caché llena: desaloja "uno" (el más antiguo)
        System.out.println("Tras guardar 'cuatro': " + cache); // {dos -> 2, tres -> 3, cuatro -> 4}
        System.out.println("¿Contiene 'uno'? " + cache.contiene("uno")); // false

        cache.guardar("dos", 20); // clave existente: actualiza sin desalojar nada
        System.out.println("Tras actualizar 'dos': " + cache); // {dos -> 20, tres -> 3, cuatro -> 4}

        cache.eliminar("tres");
        System.out.println("Tras eliminar 'tres': " + cache); // {dos -> 20, cuatro -> 4}
        System.out.println("Tamaño: " + cache.tamaño()); // 2

        System.out.println();
        System.out.println("--- Cache<Integer, String> (capacidad 2) ---");
        Cache<Integer, String> cacheInv = new Cache<>(2);
        cacheInv.guardar(1, "primero");
        cacheInv.guardar(2, "segundo");
        System.out.println("Estado: " + cacheInv); // {1 -> primero, 2 -> segundo}
        cacheInv.guardar(3, "tercero"); // desaloja la clave 1
        System.out.println("Tras guardar 3: " + cacheInv); // {2 -> segundo, 3 -> tercero}
        System.out.println("Obtener 1: " + cacheInv.obtener(1)); // null
    }
}
