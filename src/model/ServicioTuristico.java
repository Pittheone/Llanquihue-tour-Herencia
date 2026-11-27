/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author user
 */
public class ServicioTuristico {
    private String nombre;
    private double duracionViaje;

    public ServicioTuristico() {
    }

    public ServicioTuristico(String nombre, double duracionViaje) {
        this.nombre = nombre;
        this.duracionViaje = duracionViaje;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getDuracionViaje() {
        return duracionViaje;
    }

    public void setDuracionViaje(double duracionViaje) {
        this.duracionViaje = duracionViaje;
    }

    @Override
    public String toString() {
        return "ServicioTuristico{" + "nombre=" + nombre + ", duracionViaje=" + duracionViaje + '}';
    }
    
    
}
