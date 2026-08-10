/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickdelivery.controlador;

import com.mycompany.quickdelivery.modelo.EstadoPaquete;
import com.mycompany.quickdelivery.modelo.Paquete;
import com.mycompany.quickdelivery.persistencia.PaqueteDAO;
import java.sql.SQLException;
import java.util.ArrayList;

public class ControladorPaquetes {

    private PaqueteDAO paqueteDAO;

    public ControladorPaquetes() {

        paqueteDAO = new PaqueteDAO();
    }

    public boolean registrarPaquete(
            int id,
            String descripcion,
            double peso,
            String direccionOrigen,
            String direccionDestino,
            String nombreDestinatario)
            throws SQLException {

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

        return paqueteDAO.registrarPaquete(
                paquete
        );
    }

    public Paquete buscarPaquete(int id)
            throws SQLException {

        return paqueteDAO.buscarPaquete(id);
    }

    public boolean actualizarPaquete(
            int id,
            String descripcion,
            double peso,
            String direccionOrigen,
            String direccionDestino,
            String nombreDestinatario,
            EstadoPaquete estado,
            String placaVehiculo)
            throws SQLException {

        Paquete paquete = new Paquete(
                id,
                descripcion,
                peso,
                direccionOrigen,
                direccionDestino,
                nombreDestinatario,
                estado,
                placaVehiculo
        );

        return paqueteDAO.modificarPaquete(
                paquete
        );
    }

    public boolean eliminarPaquete(int id)
            throws SQLException {

        return paqueteDAO.eliminarPaquete(id);
    }

    public ArrayList<Paquete> obtenerPaquetes()
            throws SQLException {

        return paqueteDAO.consultarPaquetes();
    }
}