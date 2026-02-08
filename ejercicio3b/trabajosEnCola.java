package ejercicio3b;

import java.util.LinkedList;
import java.util.Queue;

public class trabajosEnCola {
    
private final Queue<trabajo> cola = new LinkedList<>();
    private final int CAPACIDAD = 8;
    private int totalProducidos = 0;
    private final int MAX_TRABAJOS = 30;

    public synchronized void producir(trabajo t) throws InterruptedException {
        while (cola.size() == CAPACIDAD) {
            wait();
        }
        cola.add(t);
        totalProducidos++;
        System.out.println("[COLA] Nuevo trabajo. En espera: " + cola.size());
        notifyAll();
    }

    public synchronized trabajo consumir() throws InterruptedException {
        while (cola.isEmpty()) {
            if (totalProducidos == MAX_TRABAJOS) return null;
            wait();
        }
        trabajo t = cola.poll();
        notifyAll();
        return t;
    }

    public synchronized boolean quedanTrabajos() {
        return totalProducidos < MAX_TRABAJOS || !cola.isEmpty();
    }

    public int getTotalProducidos() { return totalProducidos; }
    public int getMAX_TRABAJOS() { return MAX_TRABAJOS; }
}