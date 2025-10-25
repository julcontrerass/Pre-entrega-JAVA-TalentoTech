package tuki.excepciones;

/**
 * Excepción personalizada que se lanza cuando se intenta realizar
 * una operación que requiere más stock del disponible.
 */
public class StockInsuficienteException extends Exception {

    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }

    public StockInsuficienteException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
