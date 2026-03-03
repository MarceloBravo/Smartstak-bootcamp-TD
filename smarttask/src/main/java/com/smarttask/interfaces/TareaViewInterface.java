package com.smarttask.interfaces;

public interface TareaViewInterface {

    public int menuPrincipal();
    
    public int menuAgregarTarea();
    
    public String solicitarNombre();

    public String solicitarDescripcion();

    public int solicitarIdTarea(String mensaje);

    public void listarTareas();

    public void mostrarMensaje(String mensaje);

}
