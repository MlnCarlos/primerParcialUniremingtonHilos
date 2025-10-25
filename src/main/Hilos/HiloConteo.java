package main.Hilos;
/**
 *
 * @author carlos.loaiza.1891@miremington.edu.co
 * @author carlos.develop93@gmail.com
 */
public class HiloConteo implements Runnable{
    private int numero;

    public HiloConteo(int numero) {
        this.numero = numero;
    }
    
    @Override
    public void run() {
        try{
            for (int i = numero; i >= 1; i--) {
                System.out.println(Thread.currentThread().getName() + ": " + i);
                Thread.sleep(500);
            }
            System.out.println("Trabajo del hilo " + Thread.currentThread().getName() + " terminado.\n");
        } catch (InterruptedException e) {
            System.out.println("Hilo interrumpido: " + Thread.currentThread().getName());
        }
    }
}
