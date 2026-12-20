import java.util.EnumMap;
import java.util.EnumSet;

public class Main {
    public static void main(String[] args) {
        EnumMap<DiaSemana, EnumSet<Turno>> planificacion = new EnumMap<>(DiaSemana.class);

        // Inicialmente ningún día tiene turnos cubiertos
        for (DiaSemana dia : DiaSemana.values()) {
            planificacion.put(dia, EnumSet.noneOf(Turno.class));
        }

        // Entre semana se cubren mañana y tarde
        for (DiaSemana dia : EnumSet.range(DiaSemana.LUNES, DiaSemana.VIERNES)) {
            planificacion.get(dia).addAll(EnumSet.of(Turno.MAÑANA, Turno.TARDE));
        }

        // El sábado se cubren los tres turnos
        planificacion.get(DiaSemana.SABADO).addAll(EnumSet.allOf(Turno.class));

        // El domingo solo se cubre la mañana
        planificacion.get(DiaSemana.DOMINGO).add(Turno.MAÑANA);

        for (DiaSemana dia : DiaSemana.values()) {
            EnumSet<Turno> cubiertos = planificacion.get(dia);
            EnumSet<Turno> faltantes = EnumSet.complementOf(cubiertos);
            System.out.println(dia + " -> cubiertos: " + cubiertos + ", faltan: " + faltantes);
        }
    }
}
