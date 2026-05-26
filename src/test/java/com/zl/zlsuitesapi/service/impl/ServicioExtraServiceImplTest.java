package com.zl.zlsuitesapi.service.impl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.zl.zlsuitesapi.model.ServicioExtra;
import com.zl.zlsuitesapi.service.ServicioExtraService;

import jakarta.transaction.Transactional;

@SpringBootTest
@Transactional
class ServicioExtraServiceImplTest {

    @Autowired
    private ServicioExtraService servicioExtraService;

    private ServicioExtra servicio;

    @BeforeEach
    void inicializar() {
        servicio = new ServicioExtra("Desayuno", 15.0);
    }

    @Test
    @DisplayName("Obtener todos devuelve una lista no nula")
    void obtenerTodosDevuelveListaNoNula() {

        List<ServicioExtra> servicios = servicioExtraService.obtenerTodos();

        assertNotNull(servicios);
    }

    @Test
    @DisplayName("Obtener por id devuelve el servicio cuando existe")
    void obtenerPorIdDevuelveServicioCuandoExiste() {

        ServicioExtra guardado = servicioExtraService.guardarServicio(servicio);
        ServicioExtra encontrado = servicioExtraService.obtenerPorId(guardado.getId());

        assertNotNull(encontrado);
        assertEquals(guardado.getId(), encontrado.getId());
        assertEquals("Desayuno", encontrado.getNombre());

        servicioExtraService.eliminarServicio(guardado.getId());
    }

    @Test
    @DisplayName("Obtener por id devuelve null cuando el servicio no existe")
    void obtenerPorIdDevuelveNullCuandoServicioNoExiste() {

        ServicioExtra encontrado = servicioExtraService.obtenerPorId(999999L);

        assertNull(encontrado);
    }

    @Test
    @DisplayName("Guardar servicio guarda correctamente los datos")
    void guardarServicioGuardaCorrectamente() {

        ServicioExtra guardado = servicioExtraService.guardarServicio(servicio);

        assertNotNull(guardado);
        assertEquals("Desayuno", guardado.getNombre());
        assertEquals(15.0, guardado.getPrecio());

        servicioExtraService.eliminarServicio(guardado.getId());
    }

    @Test
    @DisplayName("Actualizar servicio modifica correctamente los datos")
    void actualizarServicioModificaCorrectamenteLosDatos() {

        ServicioExtra guardado = servicioExtraService.guardarServicio(servicio);
        ServicioExtra nuevosDatos = new ServicioExtra("Spa", 30.0);
        ServicioExtra actualizado = servicioExtraService.actualizarServicio(guardado.getId(), nuevosDatos);

        assertNotNull(actualizado);
        assertEquals("Spa", actualizado.getNombre());
        assertEquals(30.0, actualizado.getPrecio());

        servicioExtraService.eliminarServicio(actualizado.getId());
    }

    @Test
    @DisplayName("Eliminar servicio elimina correctamente el servicio")
    void eliminarServicioEliminaCorrectamente() {

        ServicioExtra guardado = servicioExtraService.guardarServicio(servicio);
        servicioExtraService.eliminarServicio(guardado.getId());
        ServicioExtra encontrado = servicioExtraService.obtenerPorId(guardado.getId());

        assertNull(encontrado);
    }
}
