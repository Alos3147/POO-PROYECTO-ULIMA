/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Cuysin
 */
public class GestionServicio 
{
    private Servicio[] servicios;
    private int cont;

    public GestionServicio() 
    {
        servicios = new Servicio[10];
        cont = 0;
    }

    public Servicio[] getServicios() {
        return servicios;
    }

    public void setServicios(Servicio[] servicios) {
        this.servicios = servicios;
    }

    public int getCont() {
        return cont;
    }

    public void setCont(int cont) {
        this.cont = cont;
    }
    
    public int IngresarServicio(Servicio ref) {
    
    
    for (int i = 0; i < cont; i++) 
    {
        
        if (servicios[i].getServicio() == ref.getServicio()) { 
            return 1; 
        }
    }

    
    if (cont < servicios.length) {
        servicios[cont] = ref; 
        cont++;                
        return 0;              
    } 
    else 
    {
        return 2;              
    }
    }   
    
    public int EliminarServicio(String servicio) 
    {
    
    for (int i = 0; i < cont; i++) {
        
        if (servicios[i].getServicio().equals(servicio)) 
        {
            
            
            for (int j = i; j < cont - 1; j++) {
                servicios[j] = servicios[j + 1];
            }
            
            
            servicios[cont - 1] = null; 
            cont = cont - 1;
            
            return 0;
        }
    }
    
    return 1; 
    }
    
    
    public int ModificarServicio(Servicio ref) 
    {

    for (int i = 0; i < cont; i++) {
        
        if (servicios[i].getServicio().equals(ref.getServicio())) {
            servicios[i] = ref;
            
            return 0; 
        }
    }

    if (cont < servicios.length) 
    {
        servicios[cont] = ref; 
        cont++;               
        
        return 1; 
    } 
    else 
    {
        return 2; 
    }
    }
    
    
    public Servicio buscarServicio(String nombreServicio) {
        for (int i = 0; i < cont; i++) {
            
            if (servicios[i].getServicio().equalsIgnoreCase(nombreServicio)) {
                return servicios[i]; 
            }
        }
        return null;
    }
    

}
