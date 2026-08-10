/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickdelivery.persistencia;
import com.mycompany.quickdelivery.modelo.Paquete;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import com.mycompany.quickdelivery.modelo.EstadoPaquete;
import java.sql.ResultSet;
import java.util.ArrayList;

public class PaqueteDAO {

    public boolean registrarPaquete(Paquete paquete)
            throws SQLException {

        String sql = "INSERT INTO paquetes "
                + "(id_paquete, descripcion, peso, "
                + "direccion_origen, direccion_destino, "
                + "nombre_destinatario, id_estado, "
                + "placa_vehiculo) "
                + "VALUES (?, ?, ?, ?, ?, ?, "
                + "(SELECT id_estado "
                + "FROM estados_paquete "
                + "WHERE nombre_estado = ?), ?)";

        try (Connection conexion
                = ConexionBD.obtenerConexion();

                PreparedStatement sentencia
                = conexion.prepareStatement(sql)) {

            sentencia.setInt(
                    1,
                    paquete.getId()
            );

            sentencia.setString(
                    2,
                    paquete.getDescripcion()
            );

            sentencia.setDouble(
                    3,
                    paquete.getPeso()
            );

            sentencia.setString(
                    4,
                    paquete.getDireccionOrigen()
            );

            sentencia.setString(
                    5,
                    paquete.getDireccionDestino()
            );

            sentencia.setString(
                    6,
                    paquete.getNombreDestinatario()
            );

            sentencia.setString(
                    7,
                    paquete.getEstado().toString()
            );

            if (paquete.getPlacaVehiculo() == null
                    || paquete.getPlacaVehiculo().isEmpty()) {

                sentencia.setNull(
                        8,
                        Types.VARCHAR
                );

            } else {

                sentencia.setString(
                        8,
                        paquete.getPlacaVehiculo()
                );
            }

            int filasAfectadas
                    = sentencia.executeUpdate();

            return filasAfectadas > 0;
        }
    }
        public Paquete buscarPaquete(int id)
            throws SQLException {

        String sql = "SELECT p.id_paquete, "
                + "p.descripcion, p.peso, "
                + "p.direccion_origen, "
                + "p.direccion_destino, "
                + "p.nombre_destinatario, "
                + "e.nombre_estado, "
                + "p.placa_vehiculo "
                + "FROM paquetes p "
                + "INNER JOIN estados_paquete e "
                + "ON p.id_estado = e.id_estado "
                + "WHERE p.id_paquete = ?";

        try (Connection conexion
                = ConexionBD.obtenerConexion();

                PreparedStatement sentencia
                = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);

            try (ResultSet resultado
                    = sentencia.executeQuery()) {

                if (resultado.next()) {

                    return new Paquete(
                            resultado.getInt("id_paquete"),
                            resultado.getString("descripcion"),
                            resultado.getDouble("peso"),
                            resultado.getString("direccion_origen"),
                            resultado.getString("direccion_destino"),
                            resultado.getString("nombre_destinatario"),
                            EstadoPaquete.valueOf(
                                    resultado.getString(
                                            "nombre_estado"
                                    )
                            ),
                            resultado.getString(
                                    "placa_vehiculo"
                            )
                    );
                }
            }
        }

        return null;
    }

    public ArrayList<Paquete> consultarPaquetes()
            throws SQLException {

        ArrayList<Paquete> listaPaquetes
                = new ArrayList<>();

        String sql = "SELECT p.id_paquete, "
                + "p.descripcion, p.peso, "
                + "p.direccion_origen, "
                + "p.direccion_destino, "
                + "p.nombre_destinatario, "
                + "e.nombre_estado, "
                + "p.placa_vehiculo "
                + "FROM paquetes p "
                + "INNER JOIN estados_paquete e "
                + "ON p.id_estado = e.id_estado "
                + "ORDER BY p.id_paquete";

        try (Connection conexion
                = ConexionBD.obtenerConexion();

                PreparedStatement sentencia
                = conexion.prepareStatement(sql);

                ResultSet resultado
                = sentencia.executeQuery()) {

            while (resultado.next()) {

                Paquete paquete = new Paquete(
                        resultado.getInt("id_paquete"),
                        resultado.getString("descripcion"),
                        resultado.getDouble("peso"),
                        resultado.getString("direccion_origen"),
                        resultado.getString("direccion_destino"),
                        resultado.getString("nombre_destinatario"),
                        EstadoPaquete.valueOf(
                                resultado.getString(
                                        "nombre_estado"
                                )
                        ),
                        resultado.getString(
                                "placa_vehiculo"
                        )
                );

                listaPaquetes.add(paquete);
            }
        }

        return listaPaquetes;
    }
        public boolean modificarPaquete(Paquete paquete)
            throws SQLException {

        String sql = "UPDATE paquetes SET "
                + "descripcion = ?, "
                + "peso = ?, "
                + "direccion_origen = ?, "
                + "direccion_destino = ?, "
                + "nombre_destinatario = ?, "
                + "id_estado = (SELECT id_estado "
                + "FROM estados_paquete "
                + "WHERE nombre_estado = ?), "
                + "placa_vehiculo = ? "
                + "WHERE id_paquete = ?";

        try (Connection conexion
                = ConexionBD.obtenerConexion();

                PreparedStatement sentencia
                = conexion.prepareStatement(sql)) {

            sentencia.setString(
                    1,
                    paquete.getDescripcion()
            );

            sentencia.setDouble(
                    2,
                    paquete.getPeso()
            );

            sentencia.setString(
                    3,
                    paquete.getDireccionOrigen()
            );

            sentencia.setString(
                    4,
                    paquete.getDireccionDestino()
            );

            sentencia.setString(
                    5,
                    paquete.getNombreDestinatario()
            );

            sentencia.setString(
                    6,
                    paquete.getEstado().toString()
            );

            if (paquete.getPlacaVehiculo() == null
                    || paquete.getPlacaVehiculo().isEmpty()) {

                sentencia.setNull(
                        7,
                        Types.VARCHAR
                );

            } else {

                sentencia.setString(
                        7,
                        paquete.getPlacaVehiculo()
                );
            }

            sentencia.setInt(
                    8,
                    paquete.getId()
            );

            int filasAfectadas
                    = sentencia.executeUpdate();

            return filasAfectadas > 0;
        }
    }

    public boolean eliminarPaquete(int id)
            throws SQLException {

        String sql = "DELETE FROM paquetes "
                + "WHERE id_paquete = ?";

        try (Connection conexion
                = ConexionBD.obtenerConexion();

                PreparedStatement sentencia
                = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);

            int filasAfectadas
                    = sentencia.executeUpdate();

            return filasAfectadas > 0;
        }
    }
}
