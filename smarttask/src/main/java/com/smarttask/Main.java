package com.smarttask;

import java.util.Scanner;

import com.smarttask.controllers.GestorTarea;
import com.smarttask.repository.TareasRepository;
import com.smarttask.services.GestorTareasService;
import com.smarttask.views.TareaView;

public class Main {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TareasRepository repo = new TareasRepository();
        GestorTareasService service = new GestorTareasService(sc, repo);
        TareaView view = new TareaView(sc, service);
        GestorTarea controller = new GestorTarea(service, view);


        System.out.println("Bien venido al gestor de tareas SmartTask!");

        int opcion;
        do{
            opcion = view.menuPrincipal();
            switch(opcion){
                case 1:
                    controller.agregarTarea();
                    break;
                case 2:
                    controller.completarTarea();
                    break;
                case 3:
                    controller.eliminarTarea();
                    break;
                case 4:
                    view.listarTareas();
                    break;
            }
        }while(opcion != 5);
        System.out.println("Gracias por usar SmartTask");
        sc.close();
    }


    
}