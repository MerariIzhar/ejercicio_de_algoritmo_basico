
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class actividad8 {
    public static void main(String[] args) {
        Scanner teclado =new Scanner(System.in);
        int anios;
        System.out.println("ingrese el anio para saber si es bisiento ");
        anios = teclado.nextInt();
        
        if(( anios % 4 == 0 && 100 !=0 )||( anios % 400 == 0)){
            System.out.println("el anio "+anios+" es bisiesto " );
        }else{
            System.out.println("el anio "+anios +" no es bisiesto");
        }
    
    
    }
    
}
