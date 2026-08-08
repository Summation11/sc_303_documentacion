package com.mycompany.quickdelivery.util;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Deque;
import java.util.concurrent.ConcurrentLinkedDeque;

/**
 * Logger de auditoría propio del sistema (no usa java.util.logging para
 * mantener control total del formato y del archivo de salida).
 *
 * Es un singleton: todos los hilos del servidor y del cliente comparten
 * la misma instancia y el mismo archivo de log, por lo que el acceso a
 * disco está sincronizado explícitamente para evitar líneas entrelazadas
 * cuando varios vehículos escriben al mismo tiempo (requisito de
 * concurrencia del Entregable 3).
 *
 * Además mantiene en memoria los últimos eventos en una
 * {@link ConcurrentLinkedDeque}, para que la interfaz Swing (VentanaPrincipal)
 * pueda mostrar auditoría en tiempo real sin tener que releer el archivo.
 *
 * @author Azael Valverde
 */
public final class AuditLogger {

    public enum Nivel {
        INFO, WARN, ERROR
    }

    private static final DateTimeFormatter FORMATO_FECHA
            = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

    private static final int MAX_EVENTOS_MEMORIA = 500;

    private static volatile AuditLogger instancia;

    private final Path archivoLog;
    private final Object candadoArchivo = new Object();
    private final Deque<String> eventosRecientes = new ConcurrentLinkedDeque<>();

    private AuditLogger(Path archivoLog) {
        this.archivoLog = archivoLog;

        try {
            if (archivoLog.getParent() != null) {
                Files.createDirectories(archivoLog.getParent());
            }
        } catch (IOException e) {
            throw new UncheckedIOException(
                    "No se pudo crear el directorio de logs: " + e.getMessage(), e);
        }
    }

    /**
     * Obtiene la instancia única del logger. La primera llamada define
     * la ruta del archivo (por defecto "logs/quickdelivery.log"); llamadas
     * posteriores devuelven siempre la misma instancia.
     */
    public static AuditLogger getInstancia() {
        return getInstancia("logs/quickdelivery.log");
    }

    public static AuditLogger getInstancia(String rutaArchivo) {
        AuditLogger resultado = instancia;

        if (resultado == null) {
            synchronized (AuditLogger.class) {
                resultado = instancia;
                if (resultado == null) {
                    instancia = resultado = new AuditLogger(Paths.get(rutaArchivo));
                }
            }
        }

        return resultado;
    }

    public void info(String origen, String mensaje) {
        registrar(Nivel.INFO, origen, mensaje);
    }

    public void warn(String origen, String mensaje) {
        registrar(Nivel.WARN, origen, mensaje);
    }

    public void error(String origen, String mensaje) {
        registrar(Nivel.ERROR, origen, mensaje);
    }

    public void error(String origen, String mensaje, Throwable causa) {
        registrar(Nivel.ERROR, origen,
                mensaje + " | Causa: " + causa.getClass().getSimpleName()
                + ": " + causa.getMessage());
    }

    /**
     * Formatea y persiste una línea de auditoría. Sincronizado sobre el
     * archivo para que múltiples hilos (uno por vehículo) no mezclen
     * líneas ni pierdan escrituras.
     */
    private void registrar(Nivel nivel, String origen, String mensaje) {

        String linea = String.format(
                "[%s] [%-5s] [%-22s] %s",
                LocalDateTime.now().format(FORMATO_FECHA),
                nivel,
                origen,
                mensaje
        );

        System.out.println(linea);

        eventosRecientes.addLast(linea);
        while (eventosRecientes.size() > MAX_EVENTOS_MEMORIA) {
            eventosRecientes.pollFirst();
        }

        synchronized (candadoArchivo) {
            try (PrintWriter escritor = new PrintWriter(
                    Files.newBufferedWriter(
                            archivoLog,
                            StandardCharsets.UTF_8,
                            StandardOpenOption.CREATE,
                            StandardOpenOption.APPEND))) {

                escritor.println(linea);

            } catch (IOException e) {
                System.err.println(
                        "No se pudo escribir en el archivo de log: "
                        + e.getMessage());
            }
        }
    }

    /**
     * Copia inmutable de los últimos eventos, para mostrarlos en la GUI.
     */
    public Iterable<String> obtenerEventosRecientes() {
        return new ConcurrentLinkedDeque<>(eventosRecientes);
    }

    public Path getArchivoLog() {
        return archivoLog;
    }
}
