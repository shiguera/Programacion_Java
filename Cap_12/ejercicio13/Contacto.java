public class Contacto {
    private String nombre;
    private String telefono;
    private String email;

    public Contacto(String nombre, String telefono, String email) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    // Formato CSV: nombre;telefono;email
    public String toCsv() {
        return nombre + ";" + telefono + ";" + email;
    }

    public static Contacto fromCsv(String linea) {
        String[] campos = linea.split(";", -1);
        return new Contacto(campos[0], campos[1], campos[2]);
    }

    @Override
    public String toString() {
        return nombre + " | Tel: " + telefono + " | Email: " + email;
    }
}
