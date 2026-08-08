/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickdelivery.modelo;
import java.time.LocalDateTime;


/**
 *
 * @author Azael Valverde
 */

public class Ubicacion {

    private double latitud;
    private double longitud;
    private LocalDateTime fechaHora;

    public Ubicacion(double latitud, double longitud) {
        this.latitud = latitud;
        this.longitud = longitud;
        this.fechaHora = LocalDateTime.now();
    }

    public double getLatitud() {
        return latitud;
    }

    public void setLatitud(double latitud) {
        this.latitud = latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public void setLongitud(double longitud) {
        this.longitud = longitud;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public void actualizarCoordenadas(double latitud, double longitud) {
        this.latitud = latitud;
        this.longitud = longitud;
        this.fechaHora = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Latitud: " + latitud
                + ", Longitud: " + longitud
                + ", Fecha y hora: " + fechaHora;
    }
}
