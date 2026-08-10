/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickdelivery;
import com.mycompany.quickdelivery.modelo.EstadoPaquete;
import com.mycompany.quickdelivery.modelo.Paquete;
import com.mycompany.quickdelivery.persistencia.PaqueteDAO;
import java.sql.SQLException;
import java.util.ArrayList;
/**
 *
 * @author Azael Valverde
 */
public class PruebaPaqueteDAO {

    public static void main(String[] args) {

        PaqueteDAO paqueteDAO
                = new PaqueteDAO();

        Paquete paquete = new Paquete(
                9001,
                "Paquete de prueba JDBC",
                4.5,
                "San José",
                "Heredia",
                "Azael Valverde",
                EstadoPaquete.PENDIENTE,
                ""
        );

        try {

            paqueteDAO.eliminarPaquete(9001);

            boolean registrado
                    = paqueteDAO.registrarPaquete(
                            paquete
                    );

            System.out.println(
                    "Registrado: " + registrado
            );

            Paquete paqueteEncontrado
                    = paqueteDAO.buscarPaquete(9001);

            if (paqueteEncontrado != null) {

                System.out.println(
                        "Encontrado: "
                        + paqueteEncontrado
                );
            }

            paquete.setDescripcion(
                    "Paquete modificado mediante JDBC"
            );

            boolean modificado
                    = paqueteDAO.modificarPaquete(
                            paquete
                    );

            System.out.println(
                    "Modificado: " + modificado
            );

            ArrayList<Paquete> listaPaquetes
                    = paqueteDAO.consultarPaquetes();

            System.out.println(
                    "Cantidad de paquetes: "
                    + listaPaquetes.size()
            );

            boolean eliminado
                    = paqueteDAO.eliminarPaquete(9001);

            System.out.println(
                    "Eliminado: " + eliminado
            );

        } catch (SQLException e) {

            System.out.println(
                    "Error con la base de datos: "
                    + e.getMessage()
            );
        }
    }
}