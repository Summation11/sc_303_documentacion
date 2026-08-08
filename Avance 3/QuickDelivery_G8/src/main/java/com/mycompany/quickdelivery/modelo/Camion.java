/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickdelivery.modelo;

/**
 *
 * @author Azael Valverde
 */

public class Camion extends Vehiculo {

    private int numeroEjes;

    public Camion(int id, String placa, double capacidadCarga,
            String estado, Ubicacion ubicacion, int numeroEjes) {
        super(id, placa, capacidadCarga, estado, ubicacion);
        this.numeroEjes = numeroEjes;
    }

    public int getNumeroEjes() {
        return numeroEjes;
    }

    public void setNumeroEjes(int numeroEjes) {
        this.numeroEjes = numeroEjes;
    }

    public double calcularCargaMax() {
        return numeroEjes * 5000.0;
    }

    @Override
    public String toString() {
        return "Camión - " + super.toString()
                + ", Número de ejes: " + numeroEjes;
    }
}
