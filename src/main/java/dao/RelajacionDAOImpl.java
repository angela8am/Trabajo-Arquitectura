/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.ArrayList;
import model.Relajacion;

/**
 *
 * @author alumno
 */
public class RelajacionDAOImpl implements IRelajacionDAO {
 
    private ArrayList<Relajacion> lista = new ArrayList<>();
 
    @Override
    public void agregar(Relajacion relajacion) {
        lista.add(relajacion);
    }
 
    @Override
    public Relajacion buscarPorIndice(int indice) {
        if (indice >= 0 && indice < lista.size()) {
            return lista.get(indice);
        }
        return null;
    }
 
    @Override
    public ArrayList<Relajacion> listarTodos() {
        return lista;
    }
 
    @Override
    public void actualizar(int indice, Relajacion relajacion) {
        if (indice >= 0 && indice < lista.size()) {
            lista.set(indice, relajacion);
        }
    }
 
    @Override
    public void eliminar(int indice) {
        if (indice >= 0 && indice < lista.size()) {
            lista.remove(indice);
        }
    }
}
