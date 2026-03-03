package com.smarttask.models;

import com.smarttask.enums.Prioridad;

public class TareaUrgente extends Tarea {

    /**
     * Constructor de la clase TareaUrgente
     * @param nombre: Título de la tarea urgente
     * @param descripcion: Descripción de la tarea urgente
     * @param prioridad: Prioridad de la tarea urgente
     */
    public TareaUrgente(String _nombre, String _descripcion) {
        super(_nombre, _descripcion, Prioridad.ALTA);
    }   
    
}
