package com.smarttask.views;

import java.util.Scanner;

import com.smarttask.interfaces.ServiceInterface;
import com.smarttask.interfaces.TareaViewInterface;

public class TareaView implements TareaViewInterface {
    Scanner sc;
    ServiceInterface service;

    public TareaView(
        Scanner sc,
        ServiceInterface service //Implementando inverción de dependencias

    ){
        this.sc = sc;
        this.service = service;
    }

    public int menuPrincipal(){
        int opcion;
        do{
            System.out.println("Menú Principal: ¿Que desea hacer?");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Completar tarea");
            System.out.println("3. Eliminar tarea");
            System.out.println("4. Listar tareas");
            System.out.println("5. Salir");
            opcion = sc.nextInt();
            sc.nextLine();
        }while(opcion < 1 || opcion > 5);
        return opcion;
    }


    public int menuAgregarTarea(){
        int opcion;
        do{
            System.out.println("¿Qué tipo de tarea desea agregar?");
            System.out.println("1. Tarea normal");
            System.out.println("2. Tarea urgente");
            System.out.println("3. cancelar");
            opcion = sc.nextInt();
            sc.nextLine();
        }while(opcion < 1 || opcion > 3);
        return opcion;
    }

    public String solicitarNombre(){
        System.out.println("Ingrese el nombre de la tarea:");
        String nombre = sc.nextLine();
        return nombre;
    } 

    public String solicitarDescripcion(){
        System.out.println("Ingrese la descripción de la tarea:");
        String descripcion = sc.nextLine();
        return descripcion;
    }
    
    public int solicitarIdTarea(String mensaje){
        System.out.println(mensaje);
        int id = sc.nextInt();
        return id;
    }

    public void listarTareas(){
        System.out.println("---- LISTADO DE TAREAS -----");
        service.listarTareas().forEach(tarea -> {
            System.out.println("ID: " + tarea.getId());
            System.out.println("Nombre: " + tarea.getNombre());
            System.out.println("Descripción: " + tarea.getDescripcion());
            System.out.println("Prioridad: " + tarea.getPrioridad());
            System.out.println("Completado: " + (tarea.isCompletado() ? "Sí" : "No"));
            System.out.println("-----------------------------");
        });
    }

    public void mostrarMensaje(String mensaje){
        System.out.println(mensaje);
    }
    
}
