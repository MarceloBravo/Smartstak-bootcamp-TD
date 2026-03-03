package com.smarttask.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.smarttask.interfaces.RepositoryInterface;
import com.smarttask.models.Tarea;

public class TareasRepository implements RepositoryInterface{
    private List<Tarea> tareas = new ArrayList<>();

    public void agregarTarea(Tarea tarea){
        tareas.add(tarea);
    
    }

    public void eliminarTarea(Tarea tarea){
        tareas.remove(tarea);
    }

    public List<Tarea> listarTareas(){
        return Collections.unmodifiableList(tareas);
    }

    public Tarea obtenerTareaPorId(int id){
        for(Tarea tarea: tareas){
            if(tarea.getId() == id){
                return tarea;
            }
        }
        return null;
    }
}
