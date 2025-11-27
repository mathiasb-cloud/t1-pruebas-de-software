package pe.edu.cibertec.tareas_api.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pe.edu.cibertec.tareas_api.model.Proyecto;
import pe.edu.cibertec.tareas_api.model.Usuario;
import pe.edu.cibertec.tareas_api.repository.ProyectoRepository;
import pe.edu.cibertec.tareas_api.repository.UsuarioRepository;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProyectoServiceTest {

    @Mock
    private ProyectoRepository proyectoRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private ProyectoService proyectoService;


    // PREGUNTA 3.a
    @Test
    void listarTodos() {
        Usuario usuario = new Usuario(1L, "Juan", "juan@correo.com", "ADMIN", true);

        Proyecto proyecto = new Proyecto(
                1L,
                "Proyecto A",
                "Descripción del proyecto",
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 6, 1),
                usuario,
                true
        );

        when(proyectoRepository.findAll()).thenReturn(Collections.singletonList(proyecto));

        var lista = proyectoService.listarTodos();

        assertNotNull(lista);
        assertEquals(1, lista.size());
        verify(proyectoRepository, times(1)).findAll();
    }


    // PREGUNTA 3.b
    @Test
    void buscarPorId_Exitoso() {
        Usuario usuario = new Usuario(1L, "Juan", "juan@correo.com", "ADMIN", true);

        Proyecto proyecto = new Proyecto(
                1L,
                "Proyecto Test",
                "Descripcion",
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 5, 1),
                usuario,
                true
        );

        when(proyectoRepository.findById(1L)).thenReturn(Optional.of(proyecto));

        var resultado = proyectoService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Proyecto Test", resultado.get().getNombre());
    }


    // PREGUNTA 3.c
    @Test
    void crear_Exitoso() {
        Usuario usuario = new Usuario(1L, "Juan", "juan@correo.com", "ADMIN", true);

        Proyecto nuevo = new Proyecto(
                null,
                "Nuevo Proyecto",
                "Descripcion nueva",
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 6, 1),
                usuario,
                true
        );

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        when(proyectoRepository.save(any(Proyecto.class))).thenAnswer(i -> {
            Proyecto p = i.getArgument(0);
            p.setId(1L);
            return p;
        });

        var creado = proyectoService.crear(nuevo);

        assertNotNull(creado);
        assertEquals(1L, creado.getId());
        assertEquals("Nuevo Proyecto", creado.getNombre());
    }


    // PREGUNTA 3.d
    @Test
    void crear_FechaInvalida() {
        Usuario usuario = new Usuario(1L, "Juan", "juan@correo.com", "ADMIN", true);

        Proyecto proyecto = new Proyecto(
                null,
                "Proyecto Inválido",
                "Desc",
                LocalDate.of(2024, 10, 10),
                LocalDate.of(2024, 5, 10),
                usuario,
                true
        );

        assertThrows(RuntimeException.class, () -> proyectoService.crear(proyecto));
    }
}
