package ejercicio3b;

import java.util.Random;

public class disenador implements Runnable {
    private final trabajosEnCola cola;

    public disenador(trabajosEnCola cola) {
        this.cola = cola;
    }

    @Override
    public void run() {
        String[] disenos = {"Folleto", "Cartel", "Tarjeta de visita"};
        Random rnd = new Random();
        try {
            while (cola.getTotalProducidos() < cola.getMAX_TRABAJOS()) {
                trabajo t = new trabajo(rnd.nextInt(100), disenos[rnd.nextInt(3)], rnd.nextInt(10) + 1, rnd.nextInt(5) + 1);
                cola.producir(t);
                // Espera aleatoria de 2-5 segundos
                Thread.sleep((rnd.nextInt(4) + 2) * 1000);
            }
            System.out.println(">>> Diseñador: He terminado de crear los 30 diseños.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
