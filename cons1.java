/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pood2.cons1;
import java.util.Scanner;
/**
 *
 * @author ALUMNO#
 */
public class Cons1 {
    
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String nombre;
        int edad;
        System.out.println("ingrese su nombre: ");
        nombre = sc.nextLine();
         System.out.println("ingrese su edad: ");
         edad = sc.nextInt();
         
         constructor co = new constructor(nombre,edad);
         System.out.println("nombre: "+co.getnombre());
         System.out.println("edad: "+co.getedad());
        
    }
}
