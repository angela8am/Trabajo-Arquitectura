/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author alumno
 */

public class Cardio {
    private String fecha;
    private double distanciaKm;
    private int duracionSegundos;
    private int nota; // ← añadido para los puntos

    // Constructor
    public Cardio(String fecha, double distanciaKm, int duracionSegundos, int nota) {
        this.fecha = fecha;
        this.distanciaKm = distanciaKm;
        this.duracionSegundos = duracionSegundos;
        this.nota = nota;
    }

    // Getters
    public String getFecha() { return fecha; }
    public double getDistanciaKm() { return distanciaKm; }
    public int getDuracionSegundos() { return duracionSegundos; }
    public int getNota() { return nota; } // ← añadido

    // Setters
    public void setFecha(String fecha) { this.fecha = fecha; }
    public void setDistanciaKm(double distanciaKm) { this.distanciaKm = distanciaKm; }
    public void setDuracionSegundos(int duracionSegundos) { this.duracionSegundos = duracionSegundos; }
    public void setNota(int nota) { this.nota = nota; } // ← añadido

    // toString
    @Override
    public String toString() {
        int min = duracionSegundos / 60;
        int seg = duracionSegundos % 60;
        return String.format("%s | Distancia: %.2f km | Duración: %02d:%02d min | Nota: %d",
                fecha, distanciaKm, min, seg, nota);
    }
}