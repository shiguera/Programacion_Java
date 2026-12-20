public class ConvertidorAEntero implements Transformador<String, Integer> {
    @Override
    public Integer transformar(String entrada) {
        return Integer.parseInt(entrada.trim());
    }
}
