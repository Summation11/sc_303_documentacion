package com.mycompany.quickdelivery.servidor;

import com.mycompany.quickdelivery.comunicacion.Protocolo;
import com.mycompany.quickdelivery.config.ConfiguracionServidor;
import com.mycompany.quickdelivery.config.ConfiguracionUtil;
import com.mycompany.quickdelivery.util.AuditLogger;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author Diego S
 */
public class ServidorQuickDelivery {

    private static final String ORIGEN = "ServidorQuickDelivery";

    private final ConfiguracionServidor configuracion;
    private final AuditLogger logger;
    private final RegistroFlota registroFlota;

    private final ConcurrentHashMap<String, AtencionVehiculo> clientesActivos;
    private final AtomicInteger conexionesHistoricas;

    private ServerSocket servidor;
    private ExecutorService poolClientes;
    private ScheduledExecutorService poolProgramado;
    private volatile boolean activo;

    public ServidorQuickDelivery() {
        this(ConfiguracionUtil.cargar());
    }

    public ServidorQuickDelivery(ConfiguracionServidor configuracion) {
        this.configuracion = configuracion;
        this.logger = AuditLogger.getInstancia(configuracion.getRutaArchivoLog());
        this.registroFlota = new RegistroFlota();
        this.clientesActivos = new ConcurrentHashMap<>();
        this.conexionesHistoricas = new AtomicInteger(0);
        this.activo = false;
    }

    public boolean isActivo() {
        return activo;
    }

    public int getCantidadClientes() {
        return clientesActivos.size();
    }

    public int getConexionesHistoricas() {
        return conexionesHistoricas.get();
    }

    public RegistroFlota getRegistroFlota() {
        return registroFlota;
    }

    public void iniciarServidor() {

        try {
            servidor = new ServerSocket(configuracion.getPuerto());
            activo = true;

           
            poolClientes = Executors.newCachedThreadPool();

          
            poolProgramado = Executors.newSingleThreadScheduledExecutor();
            poolProgramado.scheduleAtFixedRate(
                    () -> registroFlota.guardarSnapshot("snapshots"),
                    configuracion.getIntervaloSnapshotSegundos(),
                    configuracion.getIntervaloSnapshotSegundos(),
                    TimeUnit.SECONDS
            );

            registrarApagadoOrdenado();

            logger.info(ORIGEN, "Servidor '" + configuracion.getNombreServidor()
                    + "' iniciado en el puerto " + configuracion.getPuerto()
                    + " (máx. clientes: " + configuracion.getMaxClientes() + ")");

            while (activo) {

                Socket socketVehiculo = servidor.accept();

                if (clientesActivos.size() >= configuracion.getMaxClientes()) {

                    logger.warn(ORIGEN, "Conexión rechazada por capacidad máxima ("
                            + configuracion.getMaxClientes() + "). Origen: "
                            + socketVehiculo.getInetAddress());

                    rechazarPorCapacidad(socketVehiculo);
                    continue;
                }

                int numeroConexion = conexionesHistoricas.incrementAndGet();
                String idSesion = "sesion-" + numeroConexion;

                AtencionVehiculo atencionVehiculo = new AtencionVehiculo(
                        idSesion, socketVehiculo, this,
                        registroFlota, configuracion.getTimeoutLecturaMs());

                clientesActivos.put(idSesion, atencionVehiculo);

                logger.info(ORIGEN, "Nuevo vehículo conectado [" + idSesion + "] desde "
                        + socketVehiculo.getInetAddress()
                        + " | Clientes activos: " + clientesActivos.size());

                poolClientes.submit(atencionVehiculo);
            }

        } catch (IOException e) {

            if (activo) {
                logger.error(ORIGEN, "Error en el ciclo de aceptación de conexiones", e);
            }

        } finally {
            detenerServidor();
        }
    }

   
    private void rechazarPorCapacidad(Socket socket) {
        try (Socket s = socket) {
            java.io.DataOutputStream salida
                    = new java.io.DataOutputStream(s.getOutputStream());
            salida.writeUTF(Protocolo.RESPUESTA_SERVIDOR_LLENO);
            salida.flush();
        } catch (IOException e) {
            logger.warn(ORIGEN, "No se pudo notificar rechazo por capacidad: "
                    + e.getMessage());
        }
    }

   
    void removerCliente(String idSesion, String placa) {
        clientesActivos.remove(idSesion);

        if (placa != null) {
            registroFlota.quitar(placa);
        }

        logger.info(ORIGEN, "Cliente [" + idSesion + "] removido. Clientes activos: "
                + clientesActivos.size());
    }

    private void registrarApagadoOrdenado() {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            logger.info(ORIGEN, "Señal de apagado recibida, cerrando servidor...");
            detenerServidor();
        }, "hilo-apagado-servidor"));
    }

    public void detenerServidor() {

        if (!activo && servidor != null && servidor.isClosed()) {
            return;
        }

        activo = false;

        try {
            if (servidor != null && !servidor.isClosed()) {
                servidor.close();
            }
        } catch (IOException e) {
            logger.error(ORIGEN, "Error al cerrar el ServerSocket", e);
        }

        if (poolClientes != null) {
            poolClientes.shutdownNow();
        }

        if (poolProgramado != null) {
            poolProgramado.shutdownNow();
        }

        registroFlota.guardarSnapshot("snapshots");

        logger.info(ORIGEN, "Servidor QuickDelivery detenido. Conexiones históricas: "
                + conexionesHistoricas.get());
    }

    public static void main(String[] args) {
        ServidorQuickDelivery servidor = new ServidorQuickDelivery();
        servidor.iniciarServidor();
    }
}
