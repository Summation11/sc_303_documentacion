package com.mycompany.quickdelivery.config;

import com.mycompany.quickdelivery.util.AuditLogger;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Guarda y carga {@link ConfiguracionServidor} en disco usando
 * serialización binaria de objetos (ObjectOutputStream/ObjectInputStream).
 *
 * Si no existe archivo de configuración (primera ejecución), se genera
 * uno con valores por defecto y se guarda, de modo que las siguientes
 * ejecuciones del servidor sean consistentes.
 *
 * @author Azael Valverde
 */
public final class ConfiguracionUtil {

    private static final String RUTA_POR_DEFECTO = "config/servidor.config";

    private ConfiguracionUtil() {
    }

    public static void guardar(ConfiguracionServidor configuracion) {
        guardar(configuracion, RUTA_POR_DEFECTO);
    }

    public static void guardar(ConfiguracionServidor configuracion, String ruta) {

        Path path = Paths.get(ruta);

        try {
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }

            try (ObjectOutputStream salida
                    = new ObjectOutputStream(new FileOutputStream(path.toFile()))) {

                salida.writeObject(configuracion);
            }

            AuditLogger.getInstancia().info("ConfiguracionUtil",
                    "Configuración guardada en " + path.toAbsolutePath());

        } catch (IOException e) {
            AuditLogger.getInstancia().error("ConfiguracionUtil",
                    "No se pudo guardar la configuración", e);
        }
    }

    /**
     * Carga la configuración desde disco. Si el archivo no existe o está
     * corrupto, devuelve una configuración por defecto (y la persiste)
     * en lugar de fallar el arranque del servidor.
     */
    public static ConfiguracionServidor cargar() {
        return cargar(RUTA_POR_DEFECTO);
    }

    public static ConfiguracionServidor cargar(String ruta) {

        Path path = Paths.get(ruta);

        if (!Files.exists(path)) {
            AuditLogger.getInstancia().warn("ConfiguracionUtil",
                    "No existe " + path.toAbsolutePath()
                    + ", se usará configuración por defecto.");

            ConfiguracionServidor porDefecto = new ConfiguracionServidor();
            guardar(porDefecto, ruta);
            return porDefecto;
        }

        try (ObjectInputStream entrada
                = new ObjectInputStream(new FileInputStream(path.toFile()))) {

            ConfiguracionServidor configuracion
                    = (ConfiguracionServidor) entrada.readObject();

            AuditLogger.getInstancia().info("ConfiguracionUtil",
                    "Configuración cargada desde " + path.toAbsolutePath());

            return configuracion;

        } catch (IOException | ClassNotFoundException e) {
            AuditLogger.getInstancia().error("ConfiguracionUtil",
                    "Configuración corrupta o ilegible, se usará la de defecto", e);

            return new ConfiguracionServidor();
        }
    }
}
