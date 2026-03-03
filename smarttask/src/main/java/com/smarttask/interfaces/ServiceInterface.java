package com.smarttask.interfaces;

import java.util.List;
import java.util.Optional;

import com.smarttask.models.Tarea;

public interface ServiceInterface {
    
    public Tarea agregarTarea(Tarea tarea);

    public void eliminarTarea(Tarea tarea);

    public Optional<Tarea> obtenerTareaPorId(int id);

    public List<Tarea> listarTareas();

    public void completarTarea(Tarea tarea);
}
