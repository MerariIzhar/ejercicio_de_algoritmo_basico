
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class Actividad3 {
    public static void main(String[] args) {
    Scanner teclado =new Scanner(System.in);
    int num;
    do{
        System.out.println("ingrese un numero positivo de entre 1 y 15: ");
        while (!teclado.hasNextInt()){
            System.out.println("porfavor ingrese un numero entero.");
            System.out.println("ingrese un numero de entre 1 y 15: ");
            teclado.next();
        } 
        num = teclado.nextInt();
        
    if (num <1 || num > 15){
        System.out.println("el numero debe se entre 1 y 15");
    }
  }while (num <1 || num > 15);
    
        System.out.println("resultado");
        for(int i=0; i<num ; i++){
            System.out.print("*");
        }
        
}
}


