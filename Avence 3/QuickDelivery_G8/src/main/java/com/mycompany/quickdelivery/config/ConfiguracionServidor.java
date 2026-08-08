package com.mycompany.quickdelivery.config;

import java.io.Serializable;

/**
 * Configuración del servidor QuickDelivery. Implementa {@link Serializable}
 * para poder guardarse/cargarse en disco con ObjectOutputStream /
 * ObjectInputStream (requisito de serialización del Entregable 3), de modo
 * que el servidor recuerde su configuración entre ejecuciones sin
 * necesidad de base de datos.
 *
 * @author Azael Valverde
 */
public class ConfiguracionServidor implements Serializable {

    // Cambiar solo si se rompe compatibilidad del formato serializado.
    private static final long serialVersionUID = 1L;

    private int puerto;
    private int maxClientes;
    private int timeoutLecturaMs;
    private String nombreServidor;
    private String rutaArchivoLog;
    private int intervaloSnapshotSegundos;

    public ConfiguracionServidor() {
        // Valores por defecto razonables para desarrollo/pruebas locales.
        this.puerto = 5000;
        this.maxClientes = 20;
        this.timeoutLecturaMs = 30000;
        this.nombreServidor = "QuickDelivery-Servidor";
        this.rutaArchivoLog = "logs/quickdelivery.log";
        this.intervaloSnapshotSegundos = 30;
    }

    public ConfiguracionServidor(int puerto, int maxClientes, int timeoutLecturaMs,
            String nombreServidor, String rutaArchivoLog, int intervaloSnapshotSegundos) {
        this.puerto = puerto;
        this.maxClientes = maxClientes;
        this.timeoutLecturaMs = timeoutLecturaMs;
        this.nombreServidor = nombreServidor;
        this.rutaArchivoLog = rutaArchivoLog;
        this.intervaloSnapshotSegundos = intervaloSnapshotSegundos;
    }

    public int getPuerto() {
        return puerto;
    }

    public void setPuerto(int puerto) {
        this.puerto = puerto;
    }

    public int getMaxClientes() {
        return maxClientes;
    }

    public void setMaxClientes(int maxClientes) {
        this.maxClientes = maxClientes;
    }

    public int getTimeoutLecturaMs() {
        return timeoutLecturaMs;
    }

    public void setTimeoutLecturaMs(int timeoutLecturaMs) {
        this.timeoutLecturaMs = timeoutLecturaMs;
    }

    public String getNombreServidor() {
        return nombreServidor;
    }

    public void setNombreServidor(String nombreServidor) {
        this.nombreServidor = nombreServidor;
    }

    public String getRutaArchivoLog() {
        return rutaArchivoLog;
    }

    public void setRutaArchivoLog(String rutaArchivoLog) {
        this.rutaArchivoLog = rutaArchivoLog;
    }

    public int getIntervaloSnapshotSegundos() {
        return intervaloSnapshotSegundos;
    }

    public void setIntervaloSnapshotSegundos(int intervaloSnapshotSegundos) {
        this.intervaloSnapshotSegundos = intervaloSnapshotSegundos;
    }

    @Override
    public String toString() {
        return "ConfiguracionServidor{"
                + "puerto=" + puerto
                + ", maxClientes=" + maxClientes
                + ", timeoutLecturaMs=" + timeoutLecturaMs
                + ", nombreServidor='" + nombreServidor + '\''
                + ", rutaArchivoLog='" + rutaArchivoLog + '\''
                + ", intervaloSnapshotSegundos=" + intervaloSnapshotSegundos
                + '}';
    }
}
