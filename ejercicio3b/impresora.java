package ejercicio3b;

public class impresora implements Runnable {
    private final trabajosEnCola cola;
    private final String nombre;

    public impresora(trabajosEnCola cola, String nombre) {
        this.cola = cola;
        this.nombre = nombre;
    }

    @Override
    public void run() {
        try {
            while (cola.quedanTrabajos()) {
                trabajo t = cola.consumir();
                if (t != null) {
                    System.out.println(nombre + " empieza: " + t);
                    Thread.sleep(t.getTiempoImpresion() * 1000);
                    System.out.println(nombre + " TERMINADO: " + t);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}