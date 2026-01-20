package act1;

public class Contador implements Runnable {

    private String nombreContador;
    private int limite;

    public Contador(String nombreContador, int limite) {
        this.nombreContador = nombreContador;
        this.limite = limite;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= limite; i++) {
                System.out.println(nombreContador + ": " + i);
                Thread.sleep(500); // pausa de medio segundo
            }
        } catch (InterruptedException e) {
            System.out.println(nombreContador + " fue interrumpido.");
        }
    }
}

