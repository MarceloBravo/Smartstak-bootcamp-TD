package com.smarttask.models;

import com.smarttask.enums.Prioridad;

public abstract class Tarea {
    protected int id;
    protected String nombre;
    protected String descripcion;
    protected boolean completado;
    protected Prioridad prioridad;


    /**
     * Constructor de la clase Tarea
     * @param _id: Identificador único de la tarea
     * @param _nombre: Título de la tarea
     * @param _descripcion: Descripción de la tarea
     * @param _prioridad: Prioridad de la tarea
     * @param _fechaVencimiento: Fecha de vencimiento de la tarea
     */
    public Tarea(String _nombre, String _descripcion, Prioridad prioridad) {
        this.id = (int) GenerarId.generarID();
        this.nombre = _nombre;
        this.descripcion = _descripcion;
        this.prioridad = prioridad;
        this.completado = false;
    }

    /**
     * Método para obtener el ID de la tarea
     * @return  El ID de la tarea
     */
    public int getId(){
        return this.id;
    }

    /**
     * Método para obtener el título de la tarea
     * @return El título de la tarea
     */
    public String getNombre(){
        return this.nombre;
    }

    /**
     * Método para obtener la descripción de la tarea
     * @return La descripción de la tarea
     */
    public String getDescripcion(){
        return this.descripcion;
    }

    public Prioridad getPrioridad(){
        return this.prioridad;
    }

    public boolean isCompletado(){
        return this.completado;
    }

    public void completarTarea(){
        this.completado = true;
    }
    
}
