public class Ciudad {
    private final String nombre;
    private final double temperaturaMedia;

    public Ciudad(String nombre, double temperaturaMedia) {
        this.nombre = nombre;
        this.temperaturaMedia = temperaturaMedia;
    }

    public String getNombre() {
        return nombre;
    }

    public double getTemperaturaMedia() {
        return temperaturaMedia;
    }
}
