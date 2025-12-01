/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Cuysin
 */
public class Informe 
{
    private String tipo;
    private String articulo;
    private int cantidad;
    private float precio;
    private float preciotot;

    public Informe(String tipo, String articulo, int cantidad, float precio, float preciotot) {
        this.tipo = tipo;
        this.articulo = articulo;
        this.cantidad = cantidad;
        this.precio = precio;
        this.preciotot = preciotot;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getArticulo() {
        return articulo;
    }

    public void setArticulo(String articulo) {
        this.articulo = articulo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public float getPreciotot() {
        return preciotot;
    }

    public void setPreciotot(float preciotot) {
        this.preciotot = preciotot;
    }
    
    
    
    
}
