
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class actividad9 {
    public static void main(String[] args) {
        Scanner teclado =new Scanner(System.in);
        int x;
        int y;
        System.out.println("por favor ingrese 'x' y 'y' para saber el cuadrante");
        System.out.println("ingrese el punto de coordenada x: ");
        x = teclado.nextInt();
        System.out.println("ingrese el punto de coordenada y: ");
        y = teclado.nextInt();
        
        if(x > 0 && y > 0){
            System.out.println("esta en 1er cuadrante");
        }else if (x < 0 && y > 0){
             System.out.println("esta en 2er cuadrante");
        }else if (x < 0 && y < 0){
             System.out.println("esta en 3er cuadrante");
        }else if (x > 0 && y <0 ){
            System.out.println("esta en 4er cuadrante");
        }else if (x == 0 && y ==0 ){
             System.out.println("esta en el origen");
        }else if (x == 0 && y != 0){
             System.out.println("el punto esta en el eje y ");
        }else if (y == 0 && x != 0){
             System.out.println("el punto esta en el eje x ");
        }
    }
    
}
