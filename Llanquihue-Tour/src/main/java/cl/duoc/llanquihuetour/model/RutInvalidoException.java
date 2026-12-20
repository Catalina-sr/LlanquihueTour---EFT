package cl.duoc.llanquihuetour.model;

public class RutInvalidoException extends IllegalArgumentException {

    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }
}