
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class actividad7 {
     public static void main(String[] args) {
        Scanner teclado =new Scanner(System.in);
        double compra;
         System.out.println("ingrese el valor total de la compra: ");
         compra= teclado.nextDouble();
         
         if(compra >= 1000000){
             System.out.println("felicidades tienes un decuento de 20% ");
             
             double descuento_02 = compra * 0.2;
             double precioTotal_02 = compra - descuento_02;
             
             System.out.println("el total de ti compra es: "+ precioTotal_02);
             
         } else if (compra >= 100000 && compra <= 999999){
             System.out.println("felicidades tiene un descuento 10% ");
             
             double descuento_01 = compra*0.1;
             double precioTotal_01 = compra - descuento_01;
             
             System.out.println("el total de la compra es : "+precioTotal_01 );
         }else {
             System.out.println("no tiene descuento tu total de compra es: "+compra);
         
         }
     }
    
}
