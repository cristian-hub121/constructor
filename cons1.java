/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pood2.cons1;

/**
 *
 * @author ALUMNO#
 */
public class constructor {
    private String nombre;
    private int edad;
    
    public constructor(String nombre,int edad){
        
        this.edad = edad;
        this.nombre = nombre;
    }
    public String getnombre(){
        return(nombre);
    }
    public int getedad(){
        return(edad);
    }
}
