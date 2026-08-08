package com.mycompany.quickdelivery.excepciones;

/**
 *
 * @author Diego S
 */
public class ConexionException extends QuickDeliveryException {

    public ConexionException(String mensaje) {
        super(mensaje);
    }

    public ConexionException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
