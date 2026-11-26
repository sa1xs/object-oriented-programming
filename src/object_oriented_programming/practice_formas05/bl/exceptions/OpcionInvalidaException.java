package object_oriented_programming.practice_formas05.bl.exceptions;

public class OpcionInvalidaException extends Exception {
    private static final long serialVersionUID = 1L;

    public OpcionInvalidaException(String mensaje) {
        super(mensaje);
    }
}
