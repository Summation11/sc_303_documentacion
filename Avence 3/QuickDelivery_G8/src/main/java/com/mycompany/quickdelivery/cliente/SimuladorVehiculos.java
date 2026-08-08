package com.mycompany.quickdelivery.cliente;

import com.mycompany.quickdelivery.modelo.Camion;
import com.mycompany.quickdelivery.modelo.Moto;
import com.mycompany.quickdelivery.modelo.Ubicacion;
import com.mycompany.quickdelivery.modelo.Vehiculo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**

 *
 * @author Azael Valverde
 */
public class SimuladorVehiculos {

    public static void main(String[] args) throws InterruptedException {

        int cantidadVehiculos = 10;

        if (args.length > 0) {
            try {
                cantidadVehiculos = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Argumento inválido, usando valor por defecto (10).");
            }
        }

        List<ClienteVehiculo> clientes = generarClientes(cantidadVehiculos);

        // Un pool de hilos, uno por vehículo simulado, todos arrancan
        // prácticamente al mismo tiempo para forzar concurrencia real
        // en el servidor (no uno detrás del otro).
        ExecutorService pool = Executors.newFixedThreadPool(cantidadVehiculos);

        System.out.println("Lanzando " + cantidadVehiculos
                + " vehículos simultáneamente contra el servidor...");
        System.out.println();

        long inicio = System.currentTimeMillis();

        for (ClienteVehiculo cliente : clientes) {
            pool.submit(cliente);
        }

        pool.shutdown();
        boolean terminoATiempo = pool.awaitTermination(2, TimeUnit.MINUTES);

        long duracionMs = System.currentTimeMillis() - inicio;

        System.out.println();
        System.out.println("Simulación finalizada en " + duracionMs + " ms."
                + (terminoATiempo ? "" : " (Se agotó el tiempo de espera, revisar servidor)"));
    }

    /**
     * Genera una mezcla de motos y camiones con placas e ubicaciones
     * distintas, listos para conectarse concurrentemente.
     */
    private static List<ClienteVehiculo> generarClientes(int cantidad) {

        Random aleatorio = new Random();
        List<ClienteVehiculo> clientes = new ArrayList<>(cantidad);

        for (int i = 1; i <= cantidad; i++) {

            double latitud = 9.90 + aleatorio.nextDouble() * 0.1;
            double longitud = -84.10 + aleatorio.nextDouble() * 0.1;
            Ubicacion ubicacion = new Ubicacion(latitud, longitud);

            Vehiculo vehiculo;

            if (i % 2 == 0) {
                vehiculo = new Camion(
                        i, "CAMION-" + String.format("%03d", i),
                        8000.0 + aleatorio.nextInt(3000),
                        "DISPONIBLE", ubicacion, 2 + aleatorio.nextInt(2));
            } else {
                vehiculo = new Moto(
                        i, "MOTO-" + String.format("%03d", i),
                        20.0 + aleatorio.nextInt(20),
                        "DISPONIBLE", ubicacion, 150 + aleatorio.nextInt(200));
            }

            clientes.add(new ClienteVehiculo(vehiculo));
        }

        return clientes;
    }
}
