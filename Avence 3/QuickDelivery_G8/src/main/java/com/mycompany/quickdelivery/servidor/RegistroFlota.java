package com.mycompany.quickdelivery.servidor;

import com.mycompany.quickdelivery.comunicacion.EstadoVehiculoDTO;
import com.mycompany.quickdelivery.util.AuditLogger;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 * @author Diego S
 */
public class RegistroFlota {

    private final Map<String, EstadoVehiculoDTO> flota = new ConcurrentHashMap<>();
    private final AuditLogger logger = AuditLogger.getInstancia();

    public void actualizarEstado(EstadoVehiculoDTO estado) {

        if (estado == null || estado.getPlaca() == null) {
            return;
        }

        flota.put(estado.getPlaca(), estado);
    }

    public void quitar(String placa) {
        if (placa != null) {
            flota.remove(placa);
        }
    }

    public EstadoVehiculoDTO obtener(String placa) {
        return flota.get(placa);
    }

    public int tamano() {
        return flota.size();
    }

    
    public Collection<EstadoVehiculoDTO> obtenerFlotaActual() {
        return new LinkedHashMap<>(flota).values();
    }

   
    public synchronized void guardarSnapshot(String directorio) {

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String nombreArchivo = "flota_" + LocalDateTime.now().format(formato) + ".snapshot";
        Path ruta = Paths.get(directorio, nombreArchivo);

        try {
            Files.createDirectories(ruta.getParent());

            Map<String, EstadoVehiculoDTO> copia = new LinkedHashMap<>(flota);

            try (ObjectOutputStream salida
                    = new ObjectOutputStream(new FileOutputStream(ruta.toFile()))) {

                salida.writeObject((Serializable) copia);
            }

            logger.info("RegistroFlota",
                    "Snapshot de flota guardado: " + ruta
                    + " (" + copia.size() + " vehículos)");

        } catch (IOException e) {
            logger.error("RegistroFlota", "No se pudo guardar el snapshot de flota", e);
        }
    }
}
