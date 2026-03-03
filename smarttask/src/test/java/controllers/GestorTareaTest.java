package controllers;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.smarttask.interfaces.ServiceInterface;
import com.smarttask.interfaces.TareaViewInterface;
import com.smarttask.models.Tarea;
import com.smarttask.models.TareaNormal;
import com.smarttask.models.TareaUrgente;
import com.smarttask.controllers.GestorTarea;

/**
 * Tests unitarios para la clase GestorTarea usando JUnit 5 y Mockito.
 * Verifica que el controlador delegue correctamente en el servicio y la vista.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Tests del Gestor de Tareas")
public class GestorTareaTest {

    @Mock
    private ServiceInterface service;

    @Mock
    private TareaViewInterface view;

    @InjectMocks
    private GestorTarea gestorTarea;

    private Tarea tareaEjemplo;

    @BeforeEach
    void setUp() {
        // Inicialización automática por MockitoExtension
        tareaEjemplo = new TareaNormal("Tarea de prueba", "Descripción de prueba");
    }

    // ==================== TESTS PARA agregarTarea() ====================

    @Test
    @DisplayName("Debe agregar una tarea normal exitosamente")
    void testAgregarTareaNormalExitosa() {
        // Arrange
        when(view.menuAgregarTarea()).thenReturn(1); // Opción: Tarea Normal
        when(view.solicitarNombre()).thenReturn("Mi tarea");
        when(view.solicitarDescripcion()).thenReturn("Descripción");
        when(service.agregarTarea(any(Tarea.class))).thenReturn(tareaEjemplo);

        // Act
        gestorTarea.agregarTarea();

        // Assert
        // Se usar ArgumentCaptor para validar datos + interacción
        ArgumentCaptor<Tarea> captor = ArgumentCaptor.forClass(Tarea.class);
        verify(service).agregarTarea(captor.capture()); // 1. Verificamos la interacción
        
        Tarea tareaCapturada = captor.getValue();
        assertTrue(tareaCapturada instanceof TareaNormal); // 2. Verificamos el tipo
        assertEquals("Mi tarea", tareaCapturada.getNombre()); // 3. Verificamos los datos exactos
        assertEquals("Descripción", tareaCapturada.getDescripcion());
        
        verify(view).mostrarMensaje(contains("Tarea agregada exitosamente"));
    }

    @Test
    @DisplayName("Debe agregar una tarea urgente exitosamente")
    void testAgregarTareaUrgenteExitosa() {
        // Arrange
        when(view.menuAgregarTarea()).thenReturn(2); // Opción: Tarea Urgente
        when(view.solicitarNombre()).thenReturn("Tarea urgente");
        when(view.solicitarDescripcion()).thenReturn("Es importante");
        when(service.agregarTarea(any(Tarea.class))).thenReturn(tareaEjemplo);

        // Act
        gestorTarea.agregarTarea();

        // Assert
        verify(service).agregarTarea(any(TareaUrgente.class));
        verify(view).mostrarMensaje(contains("Tarea agregada exitosamente"));
    }

    @Test
    @DisplayName("Debe cancelar la adición de tarea cuando el usuario lo solicita")
    void testAgregarTareaCancelada() {
        // Arrange
        when(view.menuAgregarTarea()).thenReturn(3); // Opción: Cancelar

        // Act
        gestorTarea.agregarTarea();

        // Assert
        verify(service, never()).agregarTarea(any());
        verify(view).mostrarMensaje("Cancelando");
    }

    @Test
    @DisplayName("Debe mostrar error cuando la fábrica no puede crear la tarea (Opción inválida)")
    void testAgregarTareaFallaEnFactory() {
        // Arrange
        when(view.menuAgregarTarea()).thenReturn(4); // Opción no válida: fuera de rango (1, 2, 3)
        when(view.solicitarNombre()).thenReturn("Nombre Test");
        when(view.solicitarDescripcion()).thenReturn("Desc Test");

        // Act
        gestorTarea.agregarTarea();

        // Assert
        verify(service, never()).agregarTarea(any()); // Verifica cortocircuito en el if, la tarea no pudo ser creada por el Factory
        verify(view).mostrarMensaje("No se pudo crear la tarea"); // Verifica bloque else 
    }

    @Test
    @DisplayName("Debe mostrar error cuando el servicio falla al guardar la tarea")
    void testAgregarTareaFallaEnServicio() {
        // Arrange
        when(view.menuAgregarTarea()).thenReturn(1);
        when(view.solicitarNombre()).thenReturn("Nombre Test");
        when(view.solicitarDescripcion()).thenReturn("Desc Test");
        when(service.agregarTarea(any(Tarea.class))).thenReturn(null); // Simula fallo al guardar

        // Act
        gestorTarea.agregarTarea();

        // Assert
        verify(service).agregarTarea(any(Tarea.class));
        verify(view).mostrarMensaje("No se pudo crear la tarea"); // Verifica bloque else 
    }

    // ==================== TESTS PARA eliminarTarea() ====================

    @Test
    @DisplayName("Debe eliminar una tarea existente exitosamente")
    void testEliminarTareaExistente() {
        // Arrange
        when(view.solicitarIdTarea(anyString())).thenReturn(1);
        when(service.obtenerTareaPorId(1)).thenReturn(Optional.of(tareaEjemplo));

        // Act
        gestorTarea.eliminarTarea();

        // Assert
        verify(service).eliminarTarea(tareaEjemplo);
        verify(view).mostrarMensaje(contains("eliminada exitosamente"));
    }

    @Test
    @DisplayName("Debe mostrar error cuando la tarea no existe")
    void testEliminarTareaNoExistente() {
        // Arrange
        when(view.solicitarIdTarea(anyString())).thenReturn(999);
        when(service.obtenerTareaPorId(999)).thenReturn(Optional.empty());

        // Act
        gestorTarea.eliminarTarea();

        // Assert
        verify(service, never()).eliminarTarea(any());
        verify(view).mostrarMensaje(contains("No existe la tarea"));
    }

    @Test
    @DisplayName("Debe cancelar la eliminación cuando usuario ingresa cero")
    void testEliminarTareaCancelada() {
        // Arrange
        when(view.solicitarIdTarea(anyString())).thenReturn(0);

        // Act
        gestorTarea.eliminarTarea();

        // Assert
        verify(service, never()).eliminarTarea(any());
        verify(view).mostrarMensaje("Cancelando eliminación de tarea");
    }

    // ==================== TESTS PARA completarTarea() ====================

    @Test
    @DisplayName("Debe completar una tarea existente exitosamente")
    void testCompletarTareaExistente() {
        // Arrange
        when(view.solicitarIdTarea(anyString())).thenReturn(1);
        when(service.obtenerTareaPorId(1)).thenReturn(Optional.of(tareaEjemplo));

        // Act
        gestorTarea.completarTarea();

        // Assert
        verify(service).completarTarea(tareaEjemplo);
        verify(view).mostrarMensaje(contains("marcada como completada"));
    }

    @Test
    @DisplayName("Debe mostrar error cuando intenta completar una tarea inexistente")
    void testCompletarTareaNoExistente() {
        // Arrange
        when(view.solicitarIdTarea(anyString())).thenReturn(999);
        when(service.obtenerTareaPorId(999)).thenReturn(Optional.empty());

        // Act
        gestorTarea.completarTarea();

        // Assert
        verify(service, never()).completarTarea(any());
        verify(view).mostrarMensaje(contains("No existe la tarea"));
    }

    @Test
    @DisplayName("Debe cancelar cuando usuario ingresa cero en completar")
    void testCompletarTareaCancelada() {
        // Arrange
        when(view.solicitarIdTarea(anyString())).thenReturn(0);

        // Act
        gestorTarea.completarTarea();

        // Assert
        verify(service, never()).completarTarea(any());
        verify(view).mostrarMensaje("Cancelando acción de completar tarea");
    }
}
