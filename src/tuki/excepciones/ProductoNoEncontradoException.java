package tuki.excepciones;

/**
 * Excepción personalizada que se lanza cuando no se encuentra
 * un producto buscado.
 */
public class ProductoNoEncontradoException extends Exception {

    public ProductoNoEncontradoException(String mensaje) {
        super(mensaje);
    }

    public ProductoNoEncontradoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
