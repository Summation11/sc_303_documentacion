package com.mycompany.quickdelivery.modelo;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 * @author Diego S
 */
public class GestorPaquetes {

    private final Map<Integer, Paquete> paquetesPorId;

    public GestorPaquetes() {
        paquetesPorId = new ConcurrentHashMap<>();
    }

  
    public ArrayList<Paquete> getListaPaquetes() {
        return new ArrayList<>(paquetesPorId.values());
    }

    public boolean registrarPaquete(Paquete paquete) {

        if (paquete == null) {
            return false;
        }

  
        return paquetesPorId.putIfAbsent(paquete.getId(), paquete) == null;
    }

    public Paquete buscarPaquetePorId(int id) {
        return paquetesPorId.get(id);
    }

    public boolean actualizarPaquete(int id,
            String descripcion,
            double peso,
            String direccionOrigen,
            String direccionDestino,
            String nombreDestinatario,
            EstadoPaquete estado,
            String placaVehiculo) {

        Paquete paquete = paquetesPorId.get(id);

        if (paquete == null) {
            return false;
        }

        synchronized (paquete) {
            paquete.setDescripcion(descripcion);
            paquete.setPeso(peso);
            paquete.setDireccionOrigen(direccionOrigen);
            paquete.setDireccionDestino(direccionDestino);
            paquete.setNombreDestinatario(nombreDestinatario);
            paquete.setEstado(estado);
            paquete.setPlacaVehiculo(placaVehiculo);
        }

        return true;
    }

    public boolean eliminarPaquete(int id) {
        return paquetesPorId.remove(id) != null;
    }

    public boolean asignarVehiculoPaquete(int id, String placaVehiculo) {

        Paquete paquete = paquetesPorId.get(id);

        if (paquete == null) {
            return false;
        }

        synchronized (paquete) {
            paquete.asignarVehiculo(placaVehiculo);
        }

        return true;
    }

    public boolean marcarPaqueteEntregado(int id) {

        Paquete paquete = paquetesPorId.get(id);

        if (paquete == null) {
            return false;
        }

        synchronized (paquete) {
            paquete.marcarEntregado();
        }

        return true;
    }

    public boolean cancelarPaquete(int id) {

        Paquete paquete = paquetesPorId.get(id);

        if (paquete == null) {
            return false;
        }

        synchronized (paquete) {
            paquete.cancelarPaquete();
        }

        return true;
    }

    public int cantidadPaquetes() {
        return paquetesPorId.size();
    }

    public String mostrarPaquetes() {

        if (paquetesPorId.isEmpty()) {
            return "No hay paquetes registrados.";
        }

        StringBuilder informacion = new StringBuilder();

        for (Paquete paquete : paquetesPorId.values()) {
            informacion.append(paquete.toString()).append("\n");
        }

        return informacion.toString();
    }
}
