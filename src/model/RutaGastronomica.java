/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author user
 */
public class RutaGastronomica extends ServicioTuristico {
    private int numeroParadas;

    public RutaGastronomica(int numeroParadas) {
        this.numeroParadas = numeroParadas;
    }

    public RutaGastronomica(String nombre, double duracionViaje, int numeroParadas) {
        super(nombre, duracionViaje);
        this.numeroParadas = numeroParadas;
    }

    public int getNumeroParadas() {
        return numeroParadas;
    }

    public void setNumeroParadas(int numeroParadas) {
        this.numeroParadas = numeroParadas;
    }

@Override
public String toString() {
    return "RutaGastronomica{nombre=" + getNombre()
            + ", duracionViaje=" + getDuracionViaje() + " horas"
            + ", numeroParadas=" + numeroParadas + '}';
}
    
    
}
