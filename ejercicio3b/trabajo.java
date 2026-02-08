package ejercicio3b;

public class trabajo {
    
    private int id;
    private String diseno;
    private int numeroCopias;
    private int tiempoImpresion;

    public trabajo(int id, String diseno, int numeroCopias, int tiempoImpresion) {
        this.id = id;
        this.diseno = diseno;
        this.numeroCopias = numeroCopias;
        this.tiempoImpresion = tiempoImpresion;
    }

    @Override
    public String toString() {
        return "Trabajo " + id + " - " + diseno + " - " + numeroCopias + " (" + tiempoImpresion + "s)";
    }

    public int getTiempoImpresion() { return tiempoImpresion; }
    
}
