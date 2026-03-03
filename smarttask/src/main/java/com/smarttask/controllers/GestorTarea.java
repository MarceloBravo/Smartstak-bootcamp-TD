package com.smarttask.controllers;

import java.util.Optional;

import com.smarttask.interfaces.ControllerInterface;
import com.smarttask.interfaces.ServiceInterface;
import com.smarttask.interfaces.TareaViewInterface;
import com.smarttask.models.Tarea;
import com.smarttask.factories.TareaFactory;

/**
 * Controller principal de SmartTask que orquesta las acciones sobre las
 * tareas (crear, eliminar, completar) delegando en la capa de servicio
 * y en la vista para la interacción con el usuario.
 *
 * <p>Esta clase actúa como coordinador: no implementa lógica de negocio
 * ni persistencia directamente; en su lugar utiliza {@link ServiceInterface}
 * y {@link TareaViewInterface}.</p>
 */
public class GestorTarea implements ControllerInterface {
    ServiceInterface service;
    TareaViewInterface view;
    
    
    /**
     * Crea una instancia de {@code GestorTarea} con las dependencias necesarias.
     *
     * @param service implementación de {@link ServiceInterface} utilizada
     *                para la lógica de negocio (crear, borrar, obtener tareas)
     * @param view   implementación de {@link TareaViewInterface} encargada
     *                de la interacción con el usuario (I/O)
     */
    public GestorTarea(
        ServiceInterface service, //Implementando inverción de dependencias
        TareaViewInterface view
    ){
        this.service = service;
        this.view = view;
    }


    /**
     * Solicita los datos necesarios a la vista y delega en el servicio
     * para crear una nueva tarea. Muestra un mensaje de confirmación
     * con el identificador asignado.
     *
     * <p>El tipo de tarea (normal/urgente) se determina mediante un
     * menú provisto por la vista.</p>
     */
    public void agregarTarea() {
        Tarea nuevaTarea;
        int opcionAgregar = view.menuAgregarTarea();
        if(opcionAgregar == 3){
            view.mostrarMensaje("Cancelando");
            return;
        }
        String nombre = view.solicitarNombre();
        String descripcion = view.solicitarDescripcion();
        nuevaTarea = TareaFactory.crearTarea(opcionAgregar, nombre, descripcion);
       if(nuevaTarea != null && service.agregarTarea(nuevaTarea) != null){
            view.mostrarMensaje("Tarea agregada exitosamente con el id N°: " + nuevaTarea.getId());
        }else{
            view.mostrarMensaje("No se pudo crear la tarea");
        }
    }


    /**
     * Solicita al usuario el identificador de la tarea a eliminar, valida
     * su existencia y delega la eliminación al servicio. Muestra mensajes
     * apropiados en caso de cancelación o tarea no encontrada.
     */
    public void eliminarTarea() {
        Optional<Tarea> opt;
        int id = view.solicitarIdTarea("Ingrese el ID de la tarea a eliminar o ingresa cero (0) para cancelar");
        if(id == 0){
            view.mostrarMensaje("Cancelando eliminación de tarea");
            return;
        }
        opt = service.obtenerTareaPorId(id);
        if(!opt.isPresent()){
            view.mostrarMensaje("No existe la tarea con el ID " + id);
            return;
        }
        service.eliminarTarea(opt.get());
        view.mostrarMensaje("Tarea N° " + id + " eliminada exitosamente");
    }


    /**
     * Marca una tarea como completada. Solicita el ID al usuario, valida
     * su existencia y delega la acción al servicio.
     */
    public void completarTarea(){
        Optional<Tarea> opt;
        int id = view.solicitarIdTarea("Ingrese el ID de la tarea a completar o ingresa cero (0) para cancelar");
        if(id == 0){
            view.mostrarMensaje("Cancelando acción de completar tarea");
            return;
        }
        opt = service.obtenerTareaPorId(id);
        if(!opt.isPresent()){
            view.mostrarMensaje("No existe la tarea con el ID " + id);
            return;
        }
        service.completarTarea(opt.get());
        view.mostrarMensaje("Tarea N° " + id + " marcada como completada exitosamente");
    }
    
}
