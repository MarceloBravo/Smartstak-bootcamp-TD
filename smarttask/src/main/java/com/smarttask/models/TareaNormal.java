package com.smarttask.models;

import com.smarttask.enums.Prioridad;

public class TareaNormal extends Tarea{

    /**
     * Constructor de la clase TareaNormal
     * @param nombre: Título de la tarea normal
     * @param descripcion: Descripción de la tarea normal
     * @param prioridad: Prioridad de la tarea normal
     */
    public TareaNormal(String _nombre, String _descripcion) {
        super(_nombre, _descripcion, Prioridad.MEDIA);
    }
    
    
    
}
