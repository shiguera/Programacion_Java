public class Cuadrado implements Transformador<Integer, Integer> {
    @Override
    public Integer transformar(Integer entrada) {
        return entrada * entrada;
    }
}
