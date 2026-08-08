package com.mycompany.quickdelivery.excepciones;

/**
 *
 * @author Azael Valverde
 */
public class QuickDeliveryException extends Exception {

    public QuickDeliveryException(String mensaje) {
        super(mensaje);
    }

    public QuickDeliveryException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
