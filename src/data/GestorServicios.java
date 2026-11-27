/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;
import model.ExcursionCultural;
import model.PaseoChoris;
import model.RutaGastronomica;
/**
 *
 * @author user
 */
public class GestorServicios {
    //Crea los objs y muestra por pantalla.
     public void mostrarServiciosPrueba() {

        System.out.println("=========================================================================================");
        System.out.println("               MUESTRAS DE NUESTROS EXCELENTES Y BAKANES TOURS            ");
        System.out.println("=========================================================================================\n");
        //objs
        RutaGastronomica ruta1 = new RutaGastronomica("Ruta del Pastel y Maracuyá", 2.5, 2);
        RutaGastronomica ruta2 = new RutaGastronomica("Ruta de Morsa a la Parrilla", 3.0, 7);

        PaseoChoris paseo1 = new PaseoChoris("Navegación Extrema de Todos Los Santos", 1.0, "Lancha 7 Motores");
        PaseoChoris paseo2 = new PaseoChoris("Navegación Extrema de Vichuken", 1.0, "Lancha Con Nitro");
        PaseoChoris paseo3 = new PaseoChoris("Navegación Extrema de Valparaiso", 1.0, "Lancha Con Cohete");

        ExcursionCultural excursion1 = new ExcursionCultural("Circuito De Hyrule", 8.0, "Castillo Colocional Hyrule");
        ExcursionCultural excursion2 = new ExcursionCultural("Patrimonio de Arturo Pratt", 2.0, "Estatuas de Arturo Pratt");

        System.out.println("--- RUTAS GASTRONÓMICAS ---");
        System.out.println(ruta1);
        System.out.println(ruta2);

        System.out.println("\n--- PASEOS CHORIS ---");
        System.out.println(paseo1);
        System.out.println(paseo2);
        System.out.println(paseo3);

        System.out.println("\n--- EXCURSIONES CULTURALES ---");
        System.out.println(excursion1);
        System.out.println(excursion2);

        System.out.println("\n=========================================================================================");

    } 
}
