/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Cuysin
 */
public class GestionHabitacion 
{
    
    private Habitacion[] habitaciones;
    private int cont;

    public GestionHabitacion() 
    {
        habitaciones = new Habitacion[100];
        cont = 0;
        
    }

    public Habitacion[] getHabitaciones() {
        return habitaciones;
    }

    public void setHabitaciones(Habitacion[] habitaciones) {
        this.habitaciones = habitaciones;
    }

    public int getCont() {
        return cont;
    }

    public void setCont(int cont) {
        this.cont = cont;
    }
    
    public int IngresarHabitacion(Habitacion ref) {
    
    
    for (int i = 0; i < cont; i++) 
    {
        
        if (habitaciones[i].getNumero() == ref.getNumero()) { 
            return 1; 
        }
    }

    
    if (cont < habitaciones.length) {
        habitaciones[cont] = ref; 
        cont++;                
        return 0;              
    } 
    else 
    {
        return 2;              
    }
    }   
    
    
    public int EliminarHabitacion(int num) 
    {
    
    for (int i = 0; i < cont; i++) {
        
        if (habitaciones[i].getNumero() == num) {
            
            
            for (int j = i; j < cont - 1; j++) {
                habitaciones[j] = habitaciones[j + 1];
            }
            
            
            habitaciones[cont - 1] = null; 
            cont = cont - 1;
            
            return 0;
        }
    }
    
    return 1; 
    }
    
    public Habitacion buscarHabitacion(int numHab) {
    
    for (int i = 0; i < cont; i++) {
        if (habitaciones[i].getNumero() == numHab) {
            return habitaciones[i]; 
        }
    }
    
    
    return null; 
}
    
    public boolean cambiarEstadoHabitacion(int numero, String nuevoEstado) {
    
    for (int i = 0; i < cont; i++) {
        if (habitaciones[i].getNumero() == numero) {
 
            habitaciones[i].setEstadoHab(nuevoEstado); 
            return true; 
        }
    }
    return false; 
}
    
    public int ModificarHabitacion(Habitacion ref) 
{

    for (int i = 0; i < cont; i++) {
        
        if (habitaciones[i].getNumero() == ref.getNumero())
        { 
            habitaciones[i] = ref;
            
            return 0; 
        }
    }

    if (cont < habitaciones.length) 
    {
        habitaciones[cont] = ref; 
        cont++;               
        
        return 1; 
    } 
    else 
    {
        return 2; 
    }
    }
    
    public void VerInfo()
    {
       String cad = "";
       for(int i=0; i<cont;i++)
       {
           cad = cad + habitaciones[i].VerInfo() + "\n";
           
       }
        System.out.println(cad);
    }
    
    
}
