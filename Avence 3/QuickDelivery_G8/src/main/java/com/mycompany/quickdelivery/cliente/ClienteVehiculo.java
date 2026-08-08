/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickdelivery.cliente;
import com.mycompany.quickdelivery.comunicacion.MensajeVehiculo;
import com.mycompany.quickdelivery.comunicacion.Protocolo;
import com.mycompany.quickdelivery.modelo.Vehiculo;
import java.io.*;
import java.net.*;

/**
 *
 * @author Azael Valverde
 */

public class ClienteVehiculo implements Runnable {

    private Vehiculo vehiculo;
    private Socket socket;
    private DataOutputStream salida;
    private DataInputStream entrada;
    private boolean conectado;

    public ClienteVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
        this.conectado = false;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public boolean isConectado() {
        return conectado;
    }

    public void conectarServidor() throws IOException {
        socket = new Socket(
                Protocolo.IP_SERVIDOR,
                Protocolo.PUERTO
        );

        socket.setSoTimeout(10000);

        salida = new DataOutputStream(socket.getOutputStream());
        entrada = new DataInputStream(socket.getInputStream());
        conectado = true;

        System.out.println("Vehículo " + vehiculo.getPlaca()
                + " conectado al servidor.");
    }

    public void enviarMensaje(String tipo) throws IOException {
        MensajeVehiculo mensaje
                = new MensajeVehiculo(tipo, vehiculo);

        salida.writeUTF(mensaje.convertirATexto());
        salida.flush();

        System.out.println("Vehículo " + vehiculo.getPlaca()
                + " envió: " + mensaje.convertirATexto());

        String respuesta = entrada.readUTF();

        System.out.println("Servidor respondió al vehículo "
                + vehiculo.getPlaca() + ": " + respuesta);
    }

    public void simularMovimiento() {
        double nuevaLatitud
                = vehiculo.getUbicacion().getLatitud() + 0.001;

        double nuevaLongitud
                = vehiculo.getUbicacion().getLongitud() + 0.001;

        vehiculo.actualizarUbicacion(
                nuevaLatitud,
                nuevaLongitud
        );
    }

    public void cerrarConexion() {
        try {
            if (entrada != null) {
                entrada.close();
            }

            if (salida != null) {
                salida.close();
            }

            if (socket != null && !socket.isClosed()) {
                socket.close();
            }

            conectado = false;

            System.out.println("Vehículo " + vehiculo.getPlaca()
                    + " desconectado.");
        } catch (IOException e) {
            System.out.println("Error al cerrar la conexión: "
                    + e.getMessage());
        }
    }

    @Override
    public void run() {
        try {
            conectarServidor();

            enviarMensaje(Protocolo.CONEXION);

            vehiculo.iniciarRuta();
            enviarMensaje(Protocolo.ESTADO);

            for (int i = 1; i <= 5; i++) {
                simularMovimiento();
                enviarMensaje(Protocolo.UBICACION);

                Thread.sleep(2000);
            }

            vehiculo.detenerRuta();
            enviarMensaje(Protocolo.ESTADO);

            enviarMensaje(Protocolo.DESCONEXION);

        } catch (IOException e) {
            System.out.println("Error de comunicación del vehículo "
                    + vehiculo.getPlaca() + ": " + e.getMessage());

        } catch (InterruptedException e) {
            System.out.println("El hilo del vehículo "
                    + vehiculo.getPlaca() + " fue interrumpido.");

            Thread.currentThread().interrupt();

        } finally {
            cerrarConexion();
        }
    }
}