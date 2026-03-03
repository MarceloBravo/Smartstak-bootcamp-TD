package com.smarttask.interfaces;

import java.util.List;

import com.smarttask.models.Tarea;

public interface RepositoryInterface {

    public void agregarTarea(Tarea tarea);

    public void eliminarTarea(Tarea tarea);

    public List<Tarea> listarTareas();

    public Tarea obtenerTareaPorId(int id);
}
