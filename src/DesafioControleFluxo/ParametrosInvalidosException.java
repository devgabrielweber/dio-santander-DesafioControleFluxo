package DesafioControleFluxo;

public class ParametrosInvalidosException extends Exception {
    public ParametrosInvalidosException () {

    }

    public ParametrosInvalidosException (String message) {
        super (message);
    }

    public ParametrosInvalidosException (Throwable cause) {
        super (cause);
    }

    public ParametrosInvalidosException (String message, Throwable cause) {
        super (message, cause);
    }
}
