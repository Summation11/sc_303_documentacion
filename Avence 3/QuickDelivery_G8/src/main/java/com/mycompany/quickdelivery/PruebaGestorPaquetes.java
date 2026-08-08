/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickdelivery;

import com.mycompany.quickdelivery.modelo.EstadoPaquete;
import com.mycompany.quickdelivery.modelo.GestorPaquetes;
import com.mycompany.quickdelivery.modelo.Paquete;

/**
 *
 * @author Azael Valverde
 */
public class PruebaGestorPaquetes {

    public static void main(String[] args) {

        GestorPaquetes gestor = new GestorPaquetes();

        Paquete paquete1 = new Paquete(
                1,
                "Computadora portátil",
                3.5,
                "San José",
                "Pérez Zeledón",
                "Carlos Rodríguez",
                EstadoPaquete.PENDIENTE,
                ""
        );

        Paquete paquete2 = new Paquete(
                2,
                "Caja de documentos",
                1.2,
                "Heredia",
                "Alajuela",
                "María Fernández",
                EstadoPaquete.PENDIENTE,
                ""
        );

        boolean registrado1
                = gestor.registrarPaquete(paquete1);

        boolean registrado2
                = gestor.registrarPaquete(paquete2);

        System.out.println(
                "Paquete 1 registrado: "
                + registrado1
        );

        System.out.println(
                "Paquete 2 registrado: "
                + registrado2
        );

        System.out.println();

        System.out.println(
                "Paquetes registrados:"
        );

        System.out.println(
                gestor.mostrarPaquetes()
        );

        gestor.asignarVehiculoPaquete(
                1,
                "MOTO-001"
        );

        System.out.println(
                "Paquete 1 después de asignar vehículo:"
        );

        System.out.println(
                gestor.buscarPaquetePorId(1)
        );

        System.out.println();

        gestor.marcarPaqueteEntregado(1);

        System.out.println(
                "Paquete 1 después de entregarlo:"
        );

        System.out.println(
                gestor.buscarPaquetePorId(1)
        );

        System.out.println();

        gestor.eliminarPaquete(2);

        System.out.println(
                "Paquetes después de eliminar el paquete 2:"
        );

        System.out.println(
                gestor.mostrarPaquetes()
        );
    }
}
