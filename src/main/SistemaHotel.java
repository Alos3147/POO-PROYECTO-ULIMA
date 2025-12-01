/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Cuysin
 */
public class SistemaHotel 
{
    private GestionHuesped gestorHuesped = new GestionHuesped();
    private GestionHabitacion gestorHabitacion = new GestionHabitacion();
    private GestionServicio gestorServicio = new GestionServicio();
    private GestionEmpleado gestorEmpleado = new GestionEmpleado();
 
    
    private GestionReserva gestorReserva; 

    public SistemaHotel() {

        this.gestorReserva = new GestionReserva(
            gestorHabitacion, 
            gestorServicio, 
            gestorHuesped 
           
        );
    }
    
    // Métodos GETTER para exponer los gestores 
    public GestionHuesped getGestorHuesped() { return gestorHuesped; }
    public GestionHabitacion getGestorHabitacion() { return gestorHabitacion; }
    public GestionServicio getGestorServicio() { return gestorServicio; }
    public GestionEmpleado getGestorEmpleado() { return gestorEmpleado; }
    public GestionReserva getGestorReserva() { return gestorReserva; }

}
