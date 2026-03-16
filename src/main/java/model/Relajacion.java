/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author alumno
 */

public class Relajacion {

    // Atributos privados
    private String ejercicio;
    private final int nota = 20; 

    public Relajacion( String ejercicio) {
        this.ejercicio = ejercicio;
    }

    // Getters
    public String getEjercicio() { return ejercicio; }
    public int getNota() { return nota; }

    public void setEjercicio(String ejercicio) { this.ejercicio = ejercicio; }

    // toString
    @Override
    public String toString() {
        return String.format(" | Ejercicio: %s | Nota: %d", ejercicio, nota);
    }
}