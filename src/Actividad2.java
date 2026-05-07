
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class Actividad2 {
    public static void main(String[] args) {
    Scanner teclado =new Scanner(System.in);
    int num;
    
    do{
        System.out.println("ingrese un numero de tres digitos: ");
        while (!teclado.hasNextInt()){
            System.out.println("porfavor ingrese un numero entero.");
            System.out.println("ingrese el numero tres digitos: ");
            teclado.next();
        } 
        num = teclado.nextInt();
        
        if (num <100 || num >999){
            System.out.println("el numero debe ser de 3 digito entre 100-999 ");
        }
    }while (num <100 || num > 999 );
    
    int n1 = num/100;
    int n2 = (num /10)%10;
    int n3 = num %10;
    
    int mayor,menor,intermedio;
    
    //encontra el mayo
    
    if(n1 >= n2 && n1 >= n3){
        mayor = n1;
    }else if (n2 >= n1 && n2 >= n3){
        mayor = n2;
    }else {
        mayor= n3;
    }
    
    //encontra el menor 
    
    if(n1 <= n2 && n1 <= n3 ){
        menor=n1;
    }else if (n2 <= n1 && n2 <= n3 ){
        menor = n2;
    }else {
        menor = n3;
    }
    
    intermedio = (n1 + n2 + n3)- mayor - menor;
    
        System.out.println("el numero intermendio es: "+intermedio);
    
    } 
    
}

