/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickdelivery.modelo;

/**
 *
 * @author Azael Valverde
 */

public class Moto extends Vehiculo {

    private int cilindrada;

    public Moto(int id, String placa, double capacidadCarga,
            String estado, Ubicacion ubicacion, int cilindrada) {
        super(id, placa, capacidadCarga, estado, ubicacion);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public double calcularCombustible() {
        return cilindrada / 100.0;
    }

    @Override
    public String toString() {
        return "Moto - " + super.toString()
                + ", Cilindrada: " + cilindrada + " cc";
    }
}
