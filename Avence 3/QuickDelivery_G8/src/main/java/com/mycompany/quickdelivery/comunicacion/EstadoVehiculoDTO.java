package com.mycompany.quickdelivery.comunicacion;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author Azael Valverde
 */
public class EstadoVehiculoDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String placa;
    private final String tipoVehiculo;
    private final String estado;
    private final double latitud;
    private final double longitud;
    private final LocalDateTime ultimaActualizacion;

    public EstadoVehiculoDTO(String placa, String tipoVehiculo, String estado,
            double latitud, double longitud, LocalDateTime ultimaActualizacion) {
        this.placa = placa;
        this.tipoVehiculo = tipoVehiculo;
        this.estado = estado;
        this.latitud = latitud;
        this.longitud = longitud;
        this.ultimaActualizacion = ultimaActualizacion;
    }

    public String getPlaca() {
        return placa;
    }

    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    public String getEstado() {
        return estado;
    }

    public double getLatitud() {
        return latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public LocalDateTime getUltimaActualizacion() {
        return ultimaActualizacion;
    }

    @Override
    public String toString() {
        return "EstadoVehiculoDTO{"
                + "placa='" + placa + '\''
                + ", tipo='" + tipoVehiculo + '\''
                + ", estado='" + estado + '\''
                + ", lat=" + latitud
                + ", lon=" + longitud
                + ", actualizado=" + ultimaActualizacion
                + '}';
    }
}
