/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package resueltoparcial.clases;

import java.util.List;
import java.util.LinkedList;

/**
 *
 * @author rusok
 */
public class ListaDeTareas {
    private List<Tarea> tareas;

    public ListaDeTareas() {
        tareas = new LinkedList<>();
    }

    
    public ListaDeTareas(List<Tarea> tareas) {
        this.tareas = tareas;
    }

    public List<Tarea> getTareas() {
        return tareas;
    }

    public void setTareas(List<Tarea> tareas) {
        this.tareas = tareas;
    }
    
    public void agregarTarea(Tarea tarea){
        tareas.add(tarea);
    }
    public void eliminarTarea(int num){
        int indice = -1;
        for(Tarea t : tareas){
            indice++;
            if(t.getNumero() == num)
                break;
        }
        if(indice >= 0)
            tareas.remove(indice);
    }
    public void marcarCompletado(int num){
    int indice = -1;
        for(Tarea t : tareas){
            indice++;
            if(t.getNumero() == num)
                break;
        }
        if(indice >= 0)
            tareas.get(indice).marcarComoCompletada();
    }
}
