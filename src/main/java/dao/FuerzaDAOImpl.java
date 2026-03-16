/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.ArrayList;
import model.Fuerza;

/**
 *
 * @author alumno
 */
public class FuerzaDAOImpl implements IFuerzaDAO {
 
    private ArrayList<Fuerza> lista = new ArrayList<>();
 
    @Override
    public void agregar(Fuerza fuerza) {
        lista.add(fuerza);
    }
 
    @Override
    public Fuerza buscarPorIndice(int indice) {
        if (indice >= 0 && indice < lista.size()) {
            return lista.get(indice);
        }
        return null;
    }
 
    @Override
    public ArrayList<Fuerza> listarTodos() {
        return lista;
    }
 
    @Override
    public void actualizar(int indice, Fuerza fuerza) {
        if (indice >= 0 && indice < lista.size()) {
            lista.set(indice, fuerza);
        }
    }
 
    @Override
    public void eliminar(int indice) {
        if (indice >= 0 && indice < lista.size()) {
            lista.remove(indice);
        }
    }
}
