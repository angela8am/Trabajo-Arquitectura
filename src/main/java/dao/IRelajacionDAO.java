/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.util.ArrayList;
import model.Relajacion;

/**
 *
 * @author alumno
 */
public interface IRelajacionDAO {
    void agregar(Relajacion relajacion);
    Relajacion buscarPorIndice(int indice);
    ArrayList<Relajacion> listarTodos();
    void actualizar(int indice, Relajacion relajacion);
    void eliminar(int indice);
    
}
