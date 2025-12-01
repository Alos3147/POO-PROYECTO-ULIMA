/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Cuysin
 */
public class Prueba 
{
    public static void main(String[] args) 
    {
        Servicio s1 = new Servicio("Lavar", 1600f);
        Servicio s2 = new Servicio("Tejer", 1600f);
        Servicio s3 = new Servicio("Bailar", 1600f);      
        
        GestionServicio g1 = new GestionServicio();
        g1.IngresarServicio(s1);
        g1.IngresarServicio(s2);
        g1.IngresarServicio(s3);
        
        
        
        
    }
    
    
}
