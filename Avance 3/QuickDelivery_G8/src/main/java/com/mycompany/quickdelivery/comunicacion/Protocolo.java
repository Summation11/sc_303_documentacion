/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickdelivery.comunicacion;

/**
 *
 * @author Azael Valverde
 */
public class Protocolo {

    public static final String IP_SERVIDOR = "127.0.0.1";
    public static final int PUERTO = 5000;

    public static final String CONEXION = "CONEXION";
    public static final String UBICACION = "UBICACION";
    public static final String ESTADO = "ESTADO";
    public static final String DESCONEXION = "DESCONEXION";

    public static final String RESPUESTA_OK = "OK";
    public static final String RESPUESTA_ERROR = "ERROR";
    public static final String RESPUESTA_SERVIDOR_LLENO = "SERVIDOR_LLENO";

    public static final String SEPARADOR = ";";

    /** Cantidad mínima de campos que debe traer un mensaje válido. */
    public static final int CAMPOS_MINIMOS_MENSAJE = 8;

    /** Máximo de vehículos conectados simultáneamente que acepta el servidor. */
    public static final int MAX_CLIENTES = 20;

    /** Tiempo máximo (ms) que el servidor espera un mensaje antes de considerar
     *  la conexión inactiva y cerrarla. */
    public static final int TIMEOUT_LECTURA_MS = 30000;

    private Protocolo() {
    }
}