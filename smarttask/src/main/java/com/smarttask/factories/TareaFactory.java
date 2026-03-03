package com.smarttask.factories;

import com.smarttask.models.Tarea;
import com.smarttask.models.TareaNormal;
import com.smarttask.models.TareaUrgente;

public class TareaFactory {

    public static Tarea crearTarea(int tipo, String nombre, String descripcion){
        switch(tipo){
            case 1:
                return new TareaNormal(nombre, descripcion);
            case 2:
                return new TareaUrgente(nombre, descripcion);
            default:
                return null;
        }
    }
}
