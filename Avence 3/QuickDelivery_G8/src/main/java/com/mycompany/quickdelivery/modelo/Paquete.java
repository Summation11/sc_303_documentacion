/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickdelivery.modelo;

/**
 *
 * @author Azael Valverde
 */
public class Paquete {

    private int id;
    private String descripcion;
    private double peso;
    private String direccionOrigen;
    private String direccionDestino;
    private String nombreDestinatario;
    private EstadoPaquete estado;
    private String placaVehiculo;

    public Paquete(int id, String descripcion, double peso,
            String direccionOrigen, String direccionDestino,
            String nombreDestinatario, EstadoPaquete estado,
            String placaVehiculo) {

        this.id = id;
        this.descripcion = descripcion;
        this.peso = peso;
        this.direccionOrigen = direccionOrigen;
        this.direccionDestino = direccionDestino;
        this.nombreDestinatario = nombreDestinatario;
        this.estado = estado;
        this.placaVehiculo = placaVehiculo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getDireccionOrigen() {
        return direccionOrigen;
    }

    public void setDireccionOrigen(String direccionOrigen) {
        this.direccionOrigen = direccionOrigen;
    }

    public String getDireccionDestino() {
        return direccionDestino;
    }

    public void setDireccionDestino(String direccionDestino) {
        this.direccionDestino = direccionDestino;
    }

    public String getNombreDestinatario() {
        return nombreDestinatario;
    }

    public void setNombreDestinatario(String nombreDestinatario) {
        this.nombreDestinatario = nombreDestinatario;
    }

    public EstadoPaquete getEstado() {
        return estado;
    }

    public void setEstado(EstadoPaquete estado) {
        this.estado = estado;
    }

    public String getPlacaVehiculo() {
        return placaVehiculo;
    }

    public void setPlacaVehiculo(String placaVehiculo) {
        this.placaVehiculo = placaVehiculo;
    }

    public void asignarVehiculo(String placaVehiculo) {
        this.placaVehiculo = placaVehiculo;
        this.estado = EstadoPaquete.EN_TRANSITO;
    }

    public void marcarEntregado() {
        this.estado = EstadoPaquete.ENTREGADO;
    }

    public void cancelarPaquete() {
        this.estado = EstadoPaquete.CANCELADO;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + ", Descripción: " + descripcion
                + ", Peso: " + peso
                + ", Origen: " + direccionOrigen
                + ", Destino: " + direccionDestino
                + ", Destinatario: " + nombreDestinatario
                + ", Estado: " + estado
                + ", Vehículo: " + placaVehiculo;
    }
}