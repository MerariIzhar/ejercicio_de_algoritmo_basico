
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class actividad6 {
     public static void main(String[] args) {
        Scanner teclado =new Scanner(System.in);
        int mes;
        System.out.println("ingrese el mes para saber cuantos dia tiene: ");
        mes = teclado.nextInt();
        
        
        switch (mes){
            case 1,3,5,7,8,10,12:
                System.out.println("el mes tiene 31 dias");
                break;
            case 4,6,9,11:
                System.out.println("el mes tiene 30 dias");
                break;
            case 2:
                System.out.println("el mes tiene 28 dia");
                break;
            default:
                System.out.println("el numero que ingreso no es un mes porfavor ingrese el mes (1-12) ");
                break;
     }
     
     }
}
