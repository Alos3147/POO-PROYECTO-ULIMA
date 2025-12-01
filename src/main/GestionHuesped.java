/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Cuysin
 */
public class GestionHuesped 
{
    private Huesped[] huespedes;
    private int cont;

    public GestionHuesped() 
    {
        huespedes = new Huesped[100];
        cont = 0;
    }

    public Huesped[] getHuespedes() {
        return huespedes;
    }

    public void setHuespedes(Huesped[] huespedes) {
        this.huespedes = huespedes;
    }

    public int getCont() {
        return cont;
    }

    public void setCont(int cont) {
        this.cont = cont;
    }
    
    public int IngresarHuesped(Huesped ref) {
    
    
    for (int i = 0; i < cont; i++) 
    {
        
        if (huespedes[i].getDni() == ref.getDni()) { 
            return 1; 
        }
    }

    
    if (cont < huespedes.length) {
        huespedes[cont] = ref; 
        cont++;                
        return 0;              
    } 
    else 
    {
        return 2;              
    }
    }   
    
    public int EliminarHuesped(int dni) 
    {
    
    for (int i = 0; i < cont; i++) {
        
        if (huespedes[i].getDni() == dni) {
            
            
            for (int j = i; j < cont - 1; j++) {
                huespedes[j] = huespedes[j + 1];
            }
            
            
            huespedes[cont - 1] = null; 
            cont = cont - 1;
            
            return 0;
        }
    }
    
    return 1; 
    }
    
    public int ModificarHuesped(Huesped ref) 
{

    for (int i = 0; i < cont; i++) {
        
        if (huespedes[i].getDni() == ref.getDni()) { 
            huespedes[i] = ref;
            
            return 0; 
        }
    }

    if (cont < huespedes.length) 
    {
        huespedes[cont] = ref; 
        cont++;               
        
        return 1; 
    } 
    else 
    {
        return 2; 
    }
    }
    
    
    
    
    
}
