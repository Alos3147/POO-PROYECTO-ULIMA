/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.util.Random;
import main.ConsumoServicio;
import main.Reservacion;
import main.Servicio;

/**
 *
 * @author Cuysin
 */
public class GestionReserva 
{
    private GestionHabitacion gestionHabitacion;
    private GestionServicio gestorServicios; 
    private GestionHuesped gestorHuespedes;
    
    private Reservacion[] reservaciones;
    private int cont;

   public GestionReserva(GestionHabitacion refGH, 
                      GestionServicio refGS, 
                      GestionHuesped refGHuesped) 
{
    this.gestionHabitacion = refGH;
    this.gestorServicios = refGS;
    this.gestorHuespedes = refGHuesped;
    
    this.reservaciones = new Reservacion[100]; 
    this.cont = 0; 
}

    public GestionHabitacion getGestionHabitacion() {
        return gestionHabitacion;
    }

    public void setGestionHabitacion(GestionHabitacion gestionHabitacion) {
        this.gestionHabitacion = gestionHabitacion;
    }

    public GestionServicio getGestorServicios() {
        return gestorServicios;
    }

    public void setGestorServicios(GestionServicio gestorServicios) {
        this.gestorServicios = gestorServicios;
    }

    public GestionHuesped getGestorHuespedes() {
        return gestorHuespedes;
    }

    public void setGestorHuespedes(GestionHuesped gestorHuespedes) {
        this.gestorHuespedes = gestorHuespedes;
    }


   

    public Reservacion[] getReservaciones() {
        return reservaciones;
    }

    public void setReservaciones(Reservacion[] reservaciones) {
        this.reservaciones = reservaciones;
    }

    public int getCont() {
        return cont;
    }

    public void setCont(int cont) {
        this.cont = cont;
    }
    
    public int IngresarReservacion(Reservacion ref) {
    
    
    for (int i = 0; i < cont; i++) 
    {
        
        if (reservaciones[i].getNumRes() == ref.getNumRes()) { 
            return 1; 
        }
    }

    
    if (cont < reservaciones.length) {
        reservaciones[cont] = ref; 
        cont++;                
        return 0;              
    } 
    else 
    {
        return 2;              
    }
    }   

    public Reservacion buscarReserva(int numRes) {
        
        for (int i = 0; i < cont; i++) {

            if (reservaciones[i].getNumRes() == numRes) {
                return reservaciones[i]; 
            }
        }
        
        return null; 
    }
    
    public float calcularFacturaTotalCheckOut() {
    float totalFacturacion = 0.0f;
    
    for (int i = 0; i < cont; i++) {
        Reservacion reserva = reservaciones[i];
        

        if (reserva == null) {
            continue;
        }
        
     
        if (reserva.getEstadohab().equals("Check-Out")) {

            totalFacturacion += reserva.getFactura();
        }
    }
    
    return totalFacturacion;
}
    
   public int hacerCheckIn(int numReserva, int numHabitacion) {
    
    Reservacion reservaEncontrada = null;
    for (int i = 0; i < cont; i++) {
        if (reservaciones[i].getNumRes() == numReserva) { 
            reservaEncontrada = reservaciones[i];
            break;  
        }
    }
    if (reservaEncontrada == null) { return 1; }
    

    Habitacion habitacionEncontrada = this.gestionHabitacion.buscarHabitacion(numHabitacion);
    if (habitacionEncontrada == null) { return 2; } 
    if (!reservaEncontrada.getTipohab().equals(habitacionEncontrada.getTipo())) {
        return 3;
    }

    if (!habitacionEncontrada.getEstadoHab().equals("Limpia")) { 
        return 4; 
    }


    float precioNocheUnitario = habitacionEncontrada.getpXnoche(); 
    int noches = reservaEncontrada.getNoches(); 
    float precioTotalEstancia = precioNocheUnitario * noches;
    
    reservaEncontrada.setPrecioHab(precioTotalEstancia); 
  
    reservaEncontrada.setNumHab(numHabitacion); 
    reservaEncontrada.setEstadohab("Check-In"); 


    for(int i=0; i< this.gestionHabitacion.getCont();i++)
    {
        if(this.gestionHabitacion.getHabitaciones()[i].getNumero() == numHabitacion)
        {
            this.gestionHabitacion.getHabitaciones()[i].setEstadoHab("Ocupado");
        }
    } 
    
    return 0; 
}
    
    public int hacerCheckOut(int numReserva) {
    
    Reservacion reservaEncontrada = null;
    for (int i = 0; i < cont; i++) {
        if (reservaciones[i].getNumRes() == numReserva) {
            reservaEncontrada = reservaciones[i];
            break;
        }
    }

    if (reservaEncontrada == null) {
        return 1; 
    }

    float precioHab = reservaEncontrada.getPrecioHab();    
    float precioCons = reservaEncontrada.getPrecioCons();  
    
    float facturaTotal = precioHab + precioCons;
    

    reservaEncontrada.setFactura(facturaTotal); 

    if (reservaEncontrada.getNumHab() > 0) {
        this.gestionHabitacion.cambiarEstadoHabitacion(reservaEncontrada.getNumHab(), "Sucia");
    }
    

    reservaEncontrada.setEstadohab("Check-Out");
    
    return 0; 
}
    
    
    
    
    public void facturarReserva(int numRes) 
    {
    
        Reservacion reservaFinalizada = buscarReserva(numRes);
        if (reservaFinalizada == null) 
        {
            System.out.println("ERROR: Reserva no encontrada para facturación.");
            return;
        }

        ConsumoServicio[] consumos = reservaFinalizada.getConsumos();
        int contConsumos = reservaFinalizada.getContConsumos();
        double totalExtras = 0.0;
    
        if (contConsumos == 0) 
        {
            System.out.println("No se registraron servicios extra para esta reserva.");
            return;
        }

        System.out.println("\n--- DETALLE DE SERVICIOS EXTRA (Reserva N° " + numRes + ") ---");
    
        for (int i = 0; i < contConsumos; i++) 
        {
            ConsumoServicio consumo = consumos[i];
        
            String nombre = consumo.getServicioReferencia().getServicio();
            double precioUnidad = consumo.getServicioReferencia().getPrecio(); 
        
            System.out.printf("  - %s (x%d unidades) @ $%.2f c/u | SUBTOTAL: $%.2f%n",
                          nombre, 
                          consumo.getCantidad(),
                          precioUnidad,
                          consumo.getSubtotal());
        
            totalExtras += consumo.getSubtotal();
        }
    
        System.out.println("---------------------------------------------------------");
        System.out.printf("TOTAL SERVICIOS EXTRAS: $%.2f%n", totalExtras);
    

    }
    
   public int AnadirServicio(int numReserva, String nombreServicio, int cantidad) {
    
    float precioUnitario = 0f; 
    
    Servicio[] arregloServicios = this.gestorServicios.getServicios();
    int contServicios = this.gestorServicios.getCont();
    

    for (int i = 0; i < contServicios; i++) {

        if (arregloServicios[i].getServicio().equals(nombreServicio)) {
            precioUnitario = arregloServicios[i].getPrecio();
            break; 
        }
    }

    if (precioUnitario == -1.0f) {
        return 2; 
    }
    

    Reservacion reservaEncontrada = null;
    for (int i = 0; i < cont; i++) {
        if (reservaciones[i].getNumRes() == numReserva) { 
            reservaEncontrada = reservaciones[i];
            break;
        }
    }

    if (reservaEncontrada == null) {
        return 1;
    }
    
    
    float costoTotal = precioUnitario * cantidad;
    
    float nuevoPrecioCons = reservaEncontrada.getPrecioCons() + costoTotal;
    

    reservaEncontrada.setPrecioCons(nuevoPrecioCons); 
    
    return 0;
}
    
    }
