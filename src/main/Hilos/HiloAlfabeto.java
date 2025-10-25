package main.Hilos;

/**
 *
 * @author carlos.loaiza.1891@miremington.edu.co
 * @author carlos.develop93@gmail.com
 */
public class HiloAlfabeto implements Runnable{
    
    private char letra;

    public HiloAlfabeto(char letra) {
        this.letra = letra;
    }
    
    @Override
    public void run() {
        try{           
            for (char i = 'A'; i <= letra; i++) {
                System.out.println(Thread.currentThread().getName() + ": " + i);
                Thread.sleep(600);
            }
            System.out.println("Trabajo del hilo " + Thread.currentThread().getName() + " terminado.\n");
        } catch (InterruptedException e) {
            System.out.println("Hilo interrumpido: " + Thread.currentThread().getName());
        }
    }
}
