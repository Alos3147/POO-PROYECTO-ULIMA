/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Cuysin
 */
public class ConsumoServicio 
{
    private Servicio servicioReferencia; 
    private int cantidad;
    private double subtotal;
    
    public ConsumoServicio(Servicio servicio, int cantidad, double subtotal) {
        this.servicioReferencia = servicio;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
    }

    public Servicio getServicioReferencia() {
        return servicioReferencia;
    }

    public void setServicioReferencia(Servicio servicioReferencia) {
        this.servicioReferencia = servicioReferencia;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
    
    
}
