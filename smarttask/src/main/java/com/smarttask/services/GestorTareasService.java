package com.smarttask.services;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import com.smarttask.interfaces.RepositoryInterface;
import com.smarttask.interfaces.ServiceInterface;
import com.smarttask.models.Tarea;

public class GestorTareasService implements ServiceInterface{
    RepositoryInterface repo;
    Scanner sc;

    public GestorTareasService(
        Scanner sc,
        RepositoryInterface repo    //Implementando inverción de dependencias 
    ){
        this.sc = sc;
        this.repo = repo;
    }


    public Tarea agregarTarea(Tarea tarea){
        repo.agregarTarea(tarea);
        return tarea;
    }

    public Optional<Tarea> obtenerTareaPorId(int id){
        Tarea tarea = repo.obtenerTareaPorId(id);
        if(tarea != null){
            return Optional.of(tarea);
        }
        return Optional.empty();
    }

    
    public void eliminarTarea(Tarea tarea){
        repo.eliminarTarea(tarea);
    }


    public List<Tarea> listarTareas(){
        return repo.listarTareas();
    }
    

    public void completarTarea(Tarea tarea){
        tarea.completarTarea();
    }
}
