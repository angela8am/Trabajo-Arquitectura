/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.ArrayList;
import model.Cardio;

/**
 *
 * @author alumno
 */
public interface ICardioDAO {
    void agregar(Cardio cardio);
    Cardio buscarPorIndice(int indice);
    ArrayList<Cardio> listarTodos();
    void actualizar(int indice, Cardio cardio);
    void eliminar(int indice);
}
