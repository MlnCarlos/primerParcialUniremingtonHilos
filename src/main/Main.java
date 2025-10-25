package main;

import java.util.Scanner;
import main.Hilos.HiloAlfabeto;
import main.Hilos.HiloConteo;

/**
 *
 * @author carlos.loaiza.1891@miremington.edu.co
 * @author carlos.develop93@gmail.com
 */
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int numero;
        char letra;
        
        // ===== VALIDACIÓN DEL NÚMERO =====
        while(true){
            System.out.println("Ingrese un número entero positivo para el conteo regresivo: ");
            if(scan.hasNextInt()){
                numero = scan.nextInt();
                if(numero > 0){
                    break;
                }else{
                    System.out.println("El número debe de ser mayor que 0");
                }
            }else{
                System.out.println("Error!!... Debe de ser un número entero");
                scan.next();
            }
        }
        
        // ===== VALIDACIÓN DE LETRA =====
        while(true){
            System.out.println("Ingrese una letra (A-Z) hasta donde se mostrará el alfabeto");
            String entrada = scan.next().toUpperCase();
            if(entrada.matches("[A-Z]")){
                letra = entrada.charAt(0);
                break;
            }else{
                System.out.println("Error!!... Debe de ser una sola letra entre A y Z");
            }
        }
       
        scan.close();
        
        // ===== CREACIÓN DE LOS HILOS =====
        Thread hiloConteo = new Thread(new HiloConteo(numero), "HiloConteo");
        Thread hiloAlfabeto = new Thread(new HiloAlfabeto(letra), "HiloAlfabeto");
        
        System.out.println("\n=== EJECUTANDO HILOS ===\n");
        
        // ===== INICIO DE LOS HILOS =====
        try {
            hiloConteo.start();
            hiloConteo.join();
            
            hiloAlfabeto.start();
            hiloAlfabeto.join();
            
            System.out.println("\nAmbos hilos han finalizado correctamente.");
        } catch (InterruptedException  e) {
            System.out.println("El hilo principal fue interrumpido.");
        }
    }
    
}
