public class ConvertidorAMayusculas implements Transformador<String, String> {
    @Override
    public String transformar(String entrada) {
        return entrada.toUpperCase();
    }
}
