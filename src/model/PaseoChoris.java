/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author user
 */
public class PaseoChoris extends ServicioTuristico {
    private String tipoLancha;

    public PaseoChoris(String tipoLancha) {
        this.tipoLancha = tipoLancha;
    }

    public PaseoChoris(String nombre, double duracionViaje, String tipoLancha) {
        super(nombre, duracionViaje);
        this.tipoLancha = tipoLancha;
    }

    public String getTipoLancha() {
        return tipoLancha;
    }

    public void setTipoLancha(String tipoLancha) {
        this.tipoLancha = tipoLancha;
    }

@Override
public String toString() {
    return "PaseoChoris{nombre=" + getNombre()
            + ", duracionViaje=" + getDuracionViaje() + " horas"
            + ", tipoLancha=" + tipoLancha + '}';
}
    
    
}
