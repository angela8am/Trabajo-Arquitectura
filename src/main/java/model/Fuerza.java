/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


/**
 *
 * @author alumno
 */

public class Fuerza {
    
    // Atributos privados
    private String ejercicio;
    private int nota;

    // Constructor
    public Fuerza( String ejercicio, int nota) {
        this.ejercicio = ejercicio;
        this.nota = nota;
    }

    // Getters
    public String getEjercicio() { return ejercicio; }
    public int getNota() { return nota; }

    // Setters
    public void setEjercicio(String ejercicio) { this.ejercicio = ejercicio; }
    public void setNota(int nota) { this.nota = nota; }

    // toString
    @Override
    public String toString() {
        return String.format(" | Ejercicio: %s | Nota: %d", ejercicio, nota);
    }
}