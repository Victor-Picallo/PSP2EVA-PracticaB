package ejercicio3b;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class executor {
    
    public static void main(String[] args) {
        // 1. Inicializamos el monitor (la cola compartida)
        trabajosEnCola monitor = new trabajosEnCola();
        
        // 2. Creamos el pool de hilos (1 diseñador + 2 impresoras 3 hilos)
        ExecutorService pool = Executors.newFixedThreadPool(3);

        System.out.println("--- Disenador: Imprimiendo disenos ---");

        // 3. Lanzamos las tareas al pool
        pool.execute(new disenador(monitor));
        pool.execute(new impresora(monitor, "Impresora-1"));
        pool.execute(new impresora(monitor, "Impresora-2"));

        // 4. Cierre ordenado
        pool.shutdown();

        try {
            // Esperamos a que terminen de imprimir todo (máximo 5 minutos)
            if (!pool.awaitTermination(5, TimeUnit.MINUTES)) {
                pool.shutdownNow();
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
        }

        System.out.println("--- Jornada terminada: Imprenta cerrada ---");
    }
    
}
