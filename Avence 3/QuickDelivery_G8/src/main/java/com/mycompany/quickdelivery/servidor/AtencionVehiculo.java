package com.mycompany.quickdelivery.servidor;

import com.mycompany.quickdelivery.comunicacion.EstadoVehiculoDTO;
import com.mycompany.quickdelivery.comunicacion.Protocolo;
import com.mycompany.quickdelivery.excepciones.MensajeInvalidoException;
import com.mycompany.quickdelivery.util.AuditLogger;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.time.LocalDateTime;

/**
 *
 * @author Diego S
 */
public class AtencionVehiculo implements Runnable {

    private final String idSesion;
    private final Socket socketVehiculo;
    private final ServidorQuickDelivery servidor;
    private final RegistroFlota registroFlota;
    private final int timeoutLecturaMs;
    private final AuditLogger logger = AuditLogger.getInstancia();

    private DataInputStream entrada;
    private DataOutputStream salida;
    private volatile boolean conectado;
    private volatile String placaActual;

    public AtencionVehiculo(String idSesion, Socket socketVehiculo,
            ServidorQuickDelivery servidor, RegistroFlota registroFlota,
            int timeoutLecturaMs) {

        this.idSesion = idSesion;
        this.socketVehiculo = socketVehiculo;
        this.servidor = servidor;
        this.registroFlota = registroFlota;
        this.timeoutLecturaMs = timeoutLecturaMs;
        this.conectado = true;
    }

    public String getIdSesion() {
        return idSesion;
    }

    public boolean isConectado() {
        return conectado;
    }

    public String getPlacaActual() {
        return placaActual;
    }

    private void iniciarFlujos() throws IOException {
        socketVehiculo.setSoTimeout(timeoutLecturaMs);
        entrada = new DataInputStream(socketVehiculo.getInputStream());
        salida = new DataOutputStream(socketVehiculo.getOutputStream());
    }

   
    private String[] validarMensaje(String mensaje) throws MensajeInvalidoException {

        if (mensaje == null || mensaje.isBlank()) {
            throw new MensajeInvalidoException("Mensaje vacío recibido de [" + idSesion + "]");
        }

        String[] datos = mensaje.split(Protocolo.SEPARADOR);

        if (datos.length < Protocolo.CAMPOS_MINIMOS_MENSAJE) {
            throw new MensajeInvalidoException(
                    "Mensaje con formato inválido de [" + idSesion + "]: '"
                    + mensaje + "' (esperaba al menos "
                    + Protocolo.CAMPOS_MINIMOS_MENSAJE + " campos, llegaron "
                    + datos.length + ")");
        }

        return datos;
    }

    private void procesarMensaje(String mensaje) throws IOException {

        try {
            String[] datos = validarMensaje(mensaje);

            String tipoMensaje = datos[0];
            String tipoVehiculo = datos[2];
            String placa = datos[3];
            String estado = datos[4];
            double latitud = Double.parseDouble(datos[5]);
            double longitud = Double.parseDouble(datos[6]);

            placaActual = placa;

            registroFlota.actualizarEstado(new EstadoVehiculoDTO(
                    placa, tipoVehiculo, estado, latitud, longitud, LocalDateTime.now()));

            logger.info("AtencionVehiculo[" + idSesion + "]",
                    "Mensaje " + tipoMensaje + " de " + placa
                    + " | estado=" + estado
                    + " | lat=" + latitud + " lon=" + longitud);

            salida.writeUTF(Protocolo.RESPUESTA_OK);

        } catch (MensajeInvalidoException | NumberFormatException e) {

            logger.warn("AtencionVehiculo[" + idSesion + "]",
                    "Mensaje descartado: " + e.getMessage());

            salida.writeUTF(Protocolo.RESPUESTA_ERROR);
        }

        salida.flush();
    }

    private void cerrarConexion() {
        try {
            if (entrada != null) {
                entrada.close();
            }
            if (salida != null) {
                salida.close();
            }
            if (socketVehiculo != null && !socketVehiculo.isClosed()) {
                socketVehiculo.close();
            }
        } catch (IOException e) {
            logger.warn("AtencionVehiculo[" + idSesion + "]",
                    "Error al cerrar la conexión: " + e.getMessage());
        } finally {
            conectado = false;
            servidor.removerCliente(idSesion, placaActual);
        }
    }

    @Override
    public void run() {

        try {
            iniciarFlujos();

            logger.info("AtencionVehiculo[" + idSesion + "]",
                    "Atendiendo vehículo desde " + socketVehiculo.getInetAddress());

            while (conectado) {

                String mensaje = entrada.readUTF();

                procesarMensaje(mensaje);

                if (mensaje.startsWith(Protocolo.DESCONEXION)) {
                    conectado = false;
                    logger.info("AtencionVehiculo[" + idSesion + "]",
                            "Desconexión normal solicitada por el vehículo "
                            + (placaActual != null ? placaActual : ""));
                }
            }

        } catch (SocketTimeoutException e) {
            logger.warn("AtencionVehiculo[" + idSesion + "]",
                    "Timeout de lectura (" + timeoutLecturaMs
                    + " ms) sin recibir mensajes. Se cierra la conexión.");

        } catch (EOFException e) {
            logger.info("AtencionVehiculo[" + idSesion + "]",
                    "El vehículo cerró la conexión abruptamente.");

        } catch (IOException e) {
            logger.error("AtencionVehiculo[" + idSesion + "]",
                    "La conexión con el vehículo terminó por error de E/S", e);

        } finally {
            cerrarConexion();
        }
    }
}
