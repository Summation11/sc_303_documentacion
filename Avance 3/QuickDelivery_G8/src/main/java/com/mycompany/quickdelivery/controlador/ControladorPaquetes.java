/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickdelivery.controlador;

import com.mycompany.quickdelivery.modelo.EstadoPaquete;
import com.mycompany.quickdelivery.modelo.GestorPaquetes;
import com.mycompany.quickdelivery.modelo.Paquete;
import java.util.ArrayList;

/**
 *
 * @author Azael Valverde
 */
public class ControladorPaquetes {

    private GestorPaquetes gestorPaquetes;

    public ControladorPaquetes() {
        gestorPaquetes = new GestorPaquetes();
    }

    public GestorPaquetes getGestorPaquetes() {
        return gestorPaquetes;
    }

    public boolean registrarPaquete(int id,
            String descripcion,
            double peso,
            String direccionOrigen,
            String direccionDestino,
            String nombreDestinatario) {

        Paquete paquete = new Paquete(
                id,
                descripcion,
                peso,
                direccionOrigen,
                direccionDestino,
                nombreDestinatario,
                EstadoPaquete.PENDIENTE,
                ""
        );

        return gestorPaquetes.registrarPaquete(paquete);
    }

    public Paquete buscarPaquete(int id) {
        return gestorPaquetes.buscarPaquetePorId(id);
    }

    public boolean actualizarPaquete(int id,
            String descripcion,
            double peso,
            String direccionOrigen,
            String direccionDestino,
            String nombreDestinatario,
            EstadoPaquete estado,
            String placaVehiculo) {

        return gestorPaquetes.actualizarPaquete(
                id,
                descripcion,
                peso,
                direccionOrigen,
                direccionDestino,
                nombreDestinatario,
                estado,
                placaVehiculo
        );
    }

    public boolean eliminarPaquete(int id) {
        return gestorPaquetes.eliminarPaquete(id);
    }

    public boolean asignarVehiculo(int id,
            String placaVehiculo) {

        return gestorPaquetes.asignarVehiculoPaquete(
                id,
                placaVehiculo
        );
    }

    public boolean marcarEntregado(int id) {
        return gestorPaquetes.marcarPaqueteEntregado(id);
    }

    public boolean cancelarPaquete(int id) {
        return gestorPaquetes.cancelarPaquete(id);
    }

    public ArrayList<Paquete> obtenerPaquetes() {
        return gestorPaquetes.getListaPaquetes();
    }

    public String mostrarPaquetes() {
        return gestorPaquetes.mostrarPaquetes();
    }
}