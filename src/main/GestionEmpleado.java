/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Cuysin
 */
public class GestionEmpleado 
{
    
    private Empleado[] empleados;
    private int cont;

    public GestionEmpleado() 
    {
        empleados = new Empleado[30];
        cont = 0;
        
    }

    public Empleado[] getEmpleados() {
        return empleados;
    }

    public void setEmpleados(Empleado[] empleados) {
        this.empleados = empleados;
    }

    public int getCont() {
        return cont;
    }

    public void setCont(int cont) {
        this.cont = cont;
    }
    
    public int IngresarEmpleado(Empleado ref) {
    
    
    for (int i = 0; i < cont; i++) 
    {
        
        if (empleados[i].getDni() == ref.getDni()) { 
            return 1; 
        }
    }

    
    if (cont < empleados.length) {
        empleados[cont] = ref; 
        cont++;                
        return 0;              
    } 
    else 
    {
        return 2;              
    }
    }   
    
    public int EliminarEmpleado(int dni) 
    {
    
    for (int i = 0; i < cont; i++) {
        
        if (empleados[i].getDni() == dni) {
            
            
            for (int j = i; j < cont - 1; j++) {
                empleados[j] = empleados[j + 1];
            }
            
            
            empleados[cont - 1] = null; 
            cont = cont - 1;
            
            return 0;
        }
    }
    
    return 1; 
    }
    
    public int ModificarEmpleado(Empleado ref) 
{

    for (int i = 0; i < cont; i++) {
        
        if (empleados[i].getDni() == ref.getDni()) { 
            empleados[i] = ref;
            
            return 0; 
        }
    }

    if (cont < empleados.length) 
    {
        empleados[cont] = ref; 
        cont++;               
        
        return 1; 
    } 
    else 
    {
        return 2; 
    }
    }
    
    
}
