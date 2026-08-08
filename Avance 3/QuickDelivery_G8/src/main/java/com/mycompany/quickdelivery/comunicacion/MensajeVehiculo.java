/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickdelivery.comunicacion;
import com.mycompany.quickdelivery.modelo.Vehiculo;


/**
 *
 * @author Azael Valverde
 */

public class MensajeVehiculo {

    private String tipo;
    private Vehiculo vehiculo;

    public MensajeVehiculo(String tipo, Vehiculo vehiculo) {
        this.tipo = tipo;
        this.vehiculo = vehiculo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public String convertirATexto() {
        String separador = Protocolo.SEPARADOR;

        return tipo
                + separador + vehiculo.getId()
                + separador + vehiculo.getClass().getSimpleName()
                + separador + vehiculo.getPlaca()
                + separador + vehiculo.getEstado()
                + separador + vehiculo.getUbicacion().getLatitud()
                + separador + vehiculo.getUbicacion().getLongitud()
                + separador + vehiculo.getUbicacion().getFechaHora();
    }

    @Override
    public String toString() {
        return convertirATexto();
    }
}