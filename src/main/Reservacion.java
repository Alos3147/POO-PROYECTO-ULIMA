/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 *
 * @author Cuysin
 */
public class Reservacion 
{
    private GestionHabitacion gestionHabitacion;
    private GestionServicio gestionServicio;
    
    private ConsumoServicio[] consumos; 
    private int contConsumos;
    
    private float factura;
    private int numRes;
    private int numHab;
    private int noches;
    private float precioCons;
    private String fechaini;
    private String fechafin;
    private String tipohab;
    private String estadohab;
    private float precioHab;

    
    
    
    public Reservacion(GestionServicio serv, GestionHabitacion hab, int numRes, int numHab, int noches, String fechaini, String fechafin, String tipohab, String servExtra) {
        this.numRes = numRes;
        this.numHab = numHab;
        this.noches = noches;
        this.fechaini = fechaini;
        this.fechafin = fechafin;
        this.tipohab = tipohab;
        
        this.consumos = new ConsumoServicio[50]; 
        this.contConsumos = 0;
         
        this.gestionHabitacion = hab;
        this.gestionServicio = serv;
    }
    
    

    public Reservacion(int numRes, int numHab, int noches,  String fechaini, String fechafin, String tipohab, String estadohab) {
        this.numRes = numRes;
        this.numHab = numHab;
        this.noches = noches;
        this.precioCons = 0;
        this.precioHab = 0;
        this.factura = 0;
        this.estadohab = estadohab;
        this.fechaini = fechaini;
        this.fechafin = fechafin;
        this.tipohab = tipohab;
    }

    public String getEstadohab() {
        return estadohab;
    }

    public void setEstadohab(String estadohab) {
        this.estadohab = estadohab;
    }

    public float getPrecioHab() {
        return precioHab;
    }

    public void setPrecioHab(float precioHab) {
        this.precioHab = precioHab;
    }
    
    

    public float getPrecioCons() {
        return precioCons;
    }

    public void setPrecioCons(float precioCons) {
        this.precioCons = precioCons;
    }
    
        
    
    public GestionHabitacion getGestionHabitacion() {
        return gestionHabitacion;
    }

    public void setGestionHabitacion(GestionHabitacion gestionHabitacion) {
        this.gestionHabitacion = gestionHabitacion;
    }

    public GestionServicio getGestionServicio() {
        return gestionServicio;
    }

    public void setGestionServicio(GestionServicio gestionServicio) {
        this.gestionServicio = gestionServicio;
    }

    public ConsumoServicio[] getConsumos() {
        return consumos;
    }

    public void setConsumos(ConsumoServicio[] consumos) {
        this.consumos = consumos;
    }

    public int getContConsumos() {
        return contConsumos;
    }

    public void setContConsumos(int contConsumos) {
        this.contConsumos = contConsumos;
    }
    
    
    
    public int getNoches() {
        return noches;
    }

    public void setNoches(int noches) {
        this.noches = noches;
    }


    public float getFactura() {
        return factura;
    }

    public void setFactura(float factura) {
        this.factura = factura;
    }

    

    public int getNumHab() {
        return numHab;
    }

    public void setNumHab(int numHab) {
        this.numHab = numHab;
    }

    public int getNumRes() {
        return numRes;
    }

    public void setNumRes(int numRes) {
        this.numRes = numRes;
    }


    public String getFechaini() {
        return fechaini;
    }

    public void setFechaini(String fechaini) {
        this.fechaini = fechaini;
    }

    public String getFechafin() {
        return fechafin;
    }

    public void setFechafin(String fechafin) {
        this.fechafin = fechafin;
    }

    public String getTipohab() {
        return tipohab;
    }

    public void setTipohab(String tipohab) {
        this.tipohab = tipohab;
    }

    
    
    
    public void CalcularFactura()
    {
        for(int i=0;i<gestionHabitacion.getCont();i++)
        {
            if(this.numHab == gestionHabitacion.getHabitaciones()[i].getNumero())
            {
                this.factura = this.noches* gestionHabitacion.getHabitaciones()[i].getpXnoche();
                
            }
        }
        
    }
    
    public void agregarConsumo(ConsumoServicio nuevoConsumo) {
        if (contConsumos < consumos.length) {
            this.consumos[contConsumos] = nuevoConsumo;
            this.contConsumos++;
        }
    
        }    
}
