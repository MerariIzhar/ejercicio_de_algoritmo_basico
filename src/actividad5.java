
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class actividad5 {
    public static void main(String[] args) {
        Scanner teclado =new Scanner(System.in);
        int minuto;
        System.out.println("ingrese los minutos: ");
        minuto= teclado.nextInt();
        
        int horas = minuto/60;
        int minutosrestante= minuto %60;
        int segundo =0;
        
        if (horas >=2){
            System.out.println("¡tardo mas de dos horas!");
        }
        System.out.println(" la horas que ingesate son "+horas+ 
                ", los minutos "+minutosrestante+" y los segunado son "+segundo);
        

    }
    
}
