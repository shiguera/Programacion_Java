import java.time.LocalDateTime;

/**
 * record inmutable: cada comprobación crea una nueva instancia, nunca se
 * modifica una ya existente. Esto evita cualquier condición de carrera al
 * leer el estado de un dispositivo mientras otro hilo lo actualiza: el
 * ConcurrentHashMap solo necesita garantizar que la sustitución de la
 * referencia sea atómica, cosa que ya hace por sí mismo.
 */
public record EstadoDispositivo(String direccionIp, boolean activo, LocalDateTime ultimaComprobacion) {
}
