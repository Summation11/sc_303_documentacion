/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickdelivery.modelo;

/**
 *
 * @author Azael Valverde
 */

public class Vehiculo {

    private int id;
    private String placa;
    private double capacidadCarga;
    private String estado;
    private Ubicacion ubicacion;

    public Vehiculo(int id, String placa, double capacidadCarga,
            String estado, Ubicacion ubicacion) {
        this.id = id;
        this.placa = placa;
        this.capacidadCarga = capacidadCarga;
        this.estado = estado;
        this.ubicacion = ubicacion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(double capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    public void iniciarRuta() {
        estado = "EN RUTA";
    }

    public void detenerRuta() {
        estado = "DISPONIBLE";
    }

    public void actualizarUbicacion(double latitud, double longitud) {
        ubicacion.actualizarCoordenadas(latitud, longitud);
    }

    @Override
    public String toString() {
        return "ID: " + id
                + ", Placa: " + placa
                + ", Capacidad de carga: " + capacidadCarga
                + ", Estado: " + estado
                + ", Ubicación: " + ubicacion;
    }
}