/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Cuysin
 */
public class Habitacion 
{
    private int numero;
    private int capMax;
    private float pXnoche;
    private String tipo;
    private String estadoHab;

    public Habitacion(int numero, int capMax, float pXnoche, String tipo, String estadoHab) {
        this.numero = numero;
        this.capMax = capMax;
        this.pXnoche = pXnoche;
        this.tipo = tipo;
        this.estadoHab = estadoHab;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getCapMax() {
        return capMax;
    }

    public void setCapMax(int capMax) {
        this.capMax = capMax;
    }

    public float getpXnoche() {
        return pXnoche;
    }

    public void setpXnoche(float pXnoche) {
        this.pXnoche = pXnoche;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstadoHab() {
        return estadoHab;
    }

    public void setEstadoHab(String estadoHab) {
        this.estadoHab = estadoHab;
    }

    public String VerInfo() {
        return "Numero Habitacion: " + numero 
                + "Capacidad Maxima: " + capMax 
                + "Precio x Noche: " + pXnoche 
                + "Tipo: " + tipo + 
                "Estado de Habitacion: " + estadoHab;   
    }

    
    
    
    
    
}
