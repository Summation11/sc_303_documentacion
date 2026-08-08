package com.mycompany.quickdelivery.excepciones;

/**
 *
 * @author Diego S
 */
public class MensajeInvalidoException extends QuickDeliveryException {

    public MensajeInvalidoException(String mensaje) {
        super(mensaje);
    }

    public MensajeInvalidoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
