package act1;

public class Main {

    public static void main(String[] args) {

        Contador c1 = new Contador("Contador 1", 5);
        Contador c2 = new Contador("Contador 2", 5);
        Contador c3 = new Contador("Contador 3", 5);
        Contador c4 = new Contador("Contador 4", 5);

        Thread t1 = new Thread(c1);
        Thread t2 = new Thread(c2);
        Thread t3 = new Thread(c3);
        Thread t4 = new Thread(c4);

        try {
            t1.start();
            t1.join();

            t2.start();
            t2.join();

            t3.start();
            t3.join();

            t4.start();
            t4.join();

        } catch (InterruptedException e) {
            System.out.println("Error en la ejecución de los hilos.");
        }

        System.out.println("Todos los contadores han terminado.");
    }
}
