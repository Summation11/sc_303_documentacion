package com.mycompany.quickdelivery;

import com.mycompany.quickdelivery.modelo.EstadoPaquete;
import com.mycompany.quickdelivery.modelo.GestorPaquetes;
import com.mycompany.quickdelivery.modelo.Paquete;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author Azael Valverde
 */
public class PruebaConcurrenciaGestor {

    private static final int HILOS = 20;
    private static final int PAQUETES_POR_HILO = 50;

    public static void main(String[] args) throws InterruptedException {

        GestorPaquetes gestor = new GestorPaquetes();

        ExecutorService pool = Executors.newFixedThreadPool(HILOS);
        CountDownLatch salida = new CountDownLatch(HILOS);
        AtomicInteger registrosExitosos = new AtomicInteger(0);

        System.out.println("Lanzando " + HILOS + " hilos, "
                + PAQUETES_POR_HILO + " intentos de registro cada uno...");

        long inicio = System.currentTimeMillis();

        for (int hilo = 0; hilo < HILOS; hilo++) {

            final int idHilo = hilo;

            pool.submit(() -> {
                try {
                    for (int i = 0; i < PAQUETES_POR_HILO; i++) {

                        
                        int idPaquete = i;

                        Paquete paquete = new Paquete(
                                idPaquete,
                                "Paquete generado por hilo " + idHilo,
                                1.0 + i,
                                "Origen-" + idHilo,
                                "Destino-" + i,
                                "Cliente-" + idHilo + "-" + i,
                                EstadoPaquete.PENDIENTE,
                                ""
                        );

                        if (gestor.registrarPaquete(paquete)) {
                            registrosExitosos.incrementAndGet();
                        }
                    }
                } finally {
                    salida.countDown();
                }
            });
        }

        salida.await(30, TimeUnit.SECONDS);
        pool.shutdown();

        long duracionMs = System.currentTimeMillis() - inicio;

        System.out.println();
        System.out.println("Prueba finalizada en " + duracionMs + " ms");
        System.out.println("Registros reportados como exitosos: " + registrosExitosos.get());
        System.out.println("Paquetes realmente almacenados: " + gestor.cantidadPaquetes());
        System.out.println("IDs únicos esperados: " + PAQUETES_POR_HILO);

        boolean consistente = registrosExitosos.get() == gestor.cantidadPaquetes()
                && gestor.cantidadPaquetes() == PAQUETES_POR_HILO;

        System.out.println();
        System.out.println(consistente
                ? "RESULTADO: OK — no hubo pérdida de datos ni condiciones de carrera."
                : "RESULTADO: FALLO — hay inconsistencia, revisar sincronización.");
    }
}
