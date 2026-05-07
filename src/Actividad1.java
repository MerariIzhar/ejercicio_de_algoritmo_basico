/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Actividad1 {
    public static void main(String[] args) {
        Scanner teclado =new Scanner(System.in);
        String nombre;
        int edad;
        String nacionalidad;
        double peso;
        System.out.println("ingrese el nompre del depotista: ");
        nombre= teclado.nextLine();
        System.out.println("ingrese la edad del deportista: ");
        edad = teclado.nextInt();
        
       teclado.nextLine();   
        System.out.println("ingrese la nacionalidad del deportita: ");
        nacionalidad= teclado.nextLine();
        System.out.println("ingresar el peso del deportista (ej: 75,5)");
        peso = teclado.nextDouble();
        
        if(edad >15 && nacionalidad.equalsIgnoreCase("colombiano") && peso >= 60.0 && peso <= 90.0){
            System.out.println("el deportista "+nombre+" cumple con todas las condiciones");
       }
        else{
            System.out.println("el deportista "+ nombre +" NO cumple con las condiciones ");
        
        }
    }
    
}
