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
public class CardioDAOImpl implements ICardioDAO {
 
    private ArrayList<Cardio> lista = new ArrayList<>();
 
    @Override
    public void agregar(Cardio cardio) {
        lista.add(cardio);
    }
 
    @Override
    public Cardio buscarPorIndice(int indice) {
        if (indice >= 0 && indice < lista.size()) {
            return lista.get(indice);
        }
        return null;
    }
 
    @Override
    public ArrayList<Cardio> listarTodos() {
        return lista;
    }
 
    @Override
    public void actualizar(int indice, Cardio cardio) {
        if (indice >= 0 && indice < lista.size()) {
            lista.set(indice, cardio);
        }
    }
 
    @Override
    public void eliminar(int indice) {
        if (indice >= 0 && indice < lista.size()) {
            lista.remove(indice);
        }
    }
}
