/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.util.ArrayList;
import model.Fuerza;

/**
 *
 * @author alumno
 */
public interface IFuerzaDAO {
    void agregar(Fuerza fuerza);
    Fuerza buscarPorIndice(int indice);
    ArrayList<Fuerza> listarTodos();
    void actualizar(int indice, Fuerza fuerza);
    void eliminar(int indice);
    
}
