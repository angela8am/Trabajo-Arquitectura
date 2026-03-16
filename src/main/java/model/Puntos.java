/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author alumno
 */

public class Puntos {

    // Listas con las notas de cada actividad
    private ArrayList<Cardio> sesionesCardio;
    private ArrayList<Fuerza> sesionesFuerza;
    private ArrayList<Relajacion> sesionesRelajacion;

    // Constructor
    public Puntos() {
        this.sesionesCardio = new ArrayList<>();
        this.sesionesFuerza = new ArrayList<>();
        this.sesionesRelajacion = new ArrayList<>();
    }

    // Métodos para añadir sesiones
    public void agregarCardio(Cardio cardio) {
        sesionesCardio.add(cardio);
    }

    public void agregarFuerza(Fuerza fuerza) {
        sesionesFuerza.add(fuerza);
    }

    public void agregarRelajacion(Relajacion relajacion) {
        sesionesRelajacion.add(relajacion);
    }

    // Getters de las listas
    public ArrayList<Cardio> getSesionesCardio() { return sesionesCardio; }
    public ArrayList<Fuerza> getSesionesFuerza() { return sesionesFuerza; }
    public ArrayList<Relajacion> getSesionesRelajacion() { return sesionesRelajacion; }

    // Calcular total de puntos
    public int calcularTotal() {
        int total = 0;

        for (Cardio c : sesionesCardio) {
            total += c.getNota();
        }
        for (Fuerza f : sesionesFuerza) {
            total += f.getNota();
        }
        for (Relajacion r : sesionesRelajacion) {
            total += r.getNota();
        }

        return total;
    }

    // toString
    @Override
    public String toString() {
        return String.format("Cardio: %d sesiones | Fuerza: %d sesiones | Relajación: %d sesiones | TOTAL PUNTOS: %d",
                sesionesCardio.size(),
                sesionesFuerza.size(),
                sesionesRelajacion.size(),
                calcularTotal());
    }
}