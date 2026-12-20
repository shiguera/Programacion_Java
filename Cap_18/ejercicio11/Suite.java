public class Suite {

   @Ejecutable(descripcion = "Prueba del módulo principal", prioridad = 1)
   public void probarModuloPrincipal() {
      System.out.println("Ejecutando prueba principal");
   }

   @Ejecutable(descripcion = "Prueba de integración", prioridad = 2)
   public void probarIntegracion() {
      System.out.println("Ejecutando prueba de integración");
   }

   @Ejecutable(descripcion = "Prueba desactivada temporalmente", prioridad = 0, activo = false)
   public void pruebaDesactivada() {
      System.out.println("Esto NO debería imprimirse");
   }

   @Ejecutable(descripcion = "Prueba que falla", prioridad = 3)
   public void pruebaQueFalla() {
      throw new IllegalStateException("fallo simulado para probar la gestión de errores");
   }

   @Ejecutable(descripcion = "Prueba final", prioridad = 4)
   public void pruebaFinal() {
      System.out.println("Ejecutando prueba final (debe ejecutarse pese al fallo anterior)");
   }

   public void metodoAuxiliar() {
      System.out.println("Este método no se ejecutará (sin @Ejecutable)");
   }
}
