package pe.edu.cibertec.tareas_api.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pe.edu.cibertec.tareas_api.model.Proyecto;
import pe.edu.cibertec.tareas_api.model.Tarea;
import pe.edu.cibertec.tareas_api.model.Usuario;
import pe.edu.cibertec.tareas_api.repository.ProyectoRepository;
import pe.edu.cibertec.tareas_api.repository.TareaRepository;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TareaServiceTest {

    @Mock
    private TareaRepository tareaRepository;

    @Mock
    private ProyectoRepository proyectoRepository;

    @InjectMocks
    private TareaService tareaService;


    // PREGUNTA 4.a
    @Test
    void listarTodos() {
        Usuario usuario = new Usuario(1L, "Juan", "juan@correo.com", "ADMIN", true);

        Proyecto proyecto = new Proyecto(
                1L,
                "Proyecto X",
                "Descripción",
                LocalDate.now(),
                LocalDate.now().plusMonths(1),
                usuario,
                true
        );

        Tarea tarea = new Tarea(
                1L,
                "Tarea 1",
                "Descripción tarea",
                "PENDIENTE",
                "ALTA",
                proyecto,
                true
        );

        when(tareaRepository.findAll()).thenReturn(Collections.singletonList(tarea));

        var lista = tareaService.listarTodos();

        assertNotNull(lista);
        assertEquals(1, lista.size());
        verify(tareaRepository, times(1)).findAll();
    }


    // PREGUNTA 4.b
    @Test
    void crear_Exitoso() {
        Usuario usuario = new Usuario(1L, "Juan", "juan@correo.com", "ADMIN", true);

        Proyecto proyecto = new Proyecto(
                1L,
                "Proyecto X",
                "Descripción",
                LocalDate.now(),
                LocalDate.now().plusMonths(1),
                usuario,
                true
        );

        Tarea nueva = new Tarea(
                null,
                "Nueva tarea",
                "Descripción",
                "PENDIENTE",
                "ALTA",
                proyecto,
                true
        );

        when(proyectoRepository.findById(1L)).thenReturn(Optional.of(proyecto));

        when(tareaRepository.save(any(Tarea.class))).thenAnswer(invocation -> {
            Tarea t = invocation.getArgument(0);
            t.setId(1L);
            return t;
        });

        var creada = tareaService.crear(nueva);

        assertNotNull(creada);
        assertEquals(1L, creada.getId());
        assertEquals("Nueva tarea", creada.getTitulo());
    }


    // PREGUNTA 4.c
    @Test
    void crear_EstadoInvalido() {
        Tarea tarea = new Tarea(
                null,
                "Tarea mala",
                "Desc",
                "ESTADO_INVALIDO",
                "ALTA",
                null,
                true
        );

        assertThrows(RuntimeException.class, () -> tareaService.crear(tarea));
    }
}

