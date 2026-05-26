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

import com.zl.zlsuitesapi.model.Apartamento;
import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.service.ApartamentoService;

import jakarta.transaction.Transactional;

@SpringBootTest

@Transactional
public class ApartamentoServiceImplTest {

    @Autowired
    private ApartamentoService apartamentoService;
    private Apartamento apartamento;

    @BeforeEach
    void inicializar() {
        apartamento = new Apartamento(100, 2, 100.0);
    }

    @Test
    @DisplayName("Obtener todos devuelve una lista no nula")
    void obtenerTodosDevuelveListaNoNula() {
        List<Apartamento> apartamentos = apartamentoService.obtenerTodos();
        assertNotNull(apartamentos);
    }

    @Test
    @DisplayName("Obtener por id devuelve el apartamento cuando existe")
    void obtenerPorIdDevuelveApartamentoSiExiste() {
        Apartamento guardado = apartamentoService.guardarApartamento(apartamento);
        Apartamento encontrado = apartamentoService.obtenerPorId(guardado.getId());

        assertNotNull(encontrado);
        assertEquals(guardado.getId(), encontrado.getId());
        assertEquals(100, encontrado.getNumero());

        apartamentoService.eliminarApartamento(guardado.getId());
    }

    @Test
    @DisplayName("Obtener por id devuelve null cuando no existe")
    void obtenerPorIdDevuelveNullCuandoNoExiste() {
        Apartamento encontrado = apartamentoService.obtenerPorId(8888L);

        assertNull(encontrado);
    }

    @Test
    @DisplayName("Guardar apartamento guarda corectamente los datos")
    void guardarApartamentoGuardaCorrectamente() {
        Apartamento guardado = apartamentoService.guardarApartamento(apartamento);

        assertNotNull(guardado);
        assertEquals(100, guardado.getNumero());
        assertEquals(2, guardado.getCapacidad());
        assertEquals(100.0, guardado.getPrecioNoche());

        apartamentoService.eliminarApartamento(guardado.getId());
    }

    @Test
    @DisplayName("Actualizar apartamento modifica correctamente los datos")
    void actualizarApartamentoModificaCorrectamenteLosDatos() {
        Apartamento guardado = apartamentoService.guardarApartamento(apartamento);
        Apartamento nuevosDatos = new Apartamento(888, 5, 200.0);

        Apartamento actualizado = apartamentoService.actualizarApartamento(guardado.getId(), nuevosDatos);

        assertNotNull(actualizado);
        assertEquals(888, actualizado.getNumero());
        assertEquals(5, actualizado.getCapacidad());
        assertEquals(200.0, actualizado.getPrecioNoche());

        apartamentoService.eliminarApartamento(actualizado.getId());
    }

    @Test
    @DisplayName("Obtener por número devuelve el apartamento correcto")
    void obtenerPorNumeroDevuelveApartamentoCorrecto() {
        Apartamento guardado = apartamentoService.guardarApartamento(apartamento);
        Apartamento encontrado = apartamentoService.obtenerPorNumero(100);

        assertNotNull(encontrado);
        assertEquals(guardado.getId(), encontrado.getId());
        assertEquals(100, encontrado.getNumero());

        apartamentoService.eliminarApartamento(guardado.getId());
    }

    @Test
    @DisplayName("Eliminar apartamento elimina el apartamento correctamente")
    void eliminarApartamentoEliminaCorrectamente() {
        Apartamento guardado = apartamentoService.guardarApartamento(apartamento);

        apartamentoService.eliminarApartamento(guardado.getId());
        Apartamento encontrado = apartamentoService.obtenerPorId(guardado.getId());

        assertNull(encontrado);
    }

    @Test
    @DisplayName("Obtener reservas devuelve una lista no nula cuando el apartamento existe")
    void obtenerReservasDevuelveListaDeReservasNoNulaSiApartamentoExiste() {
        Apartamento guardado = apartamentoService.guardarApartamento(apartamento);
        List<Reserva> reservas = apartamentoService.obtenerReservas(guardado.getId());

        assertNotNull(reservas);
    }

    @Test
    @DisplayName("Obtener reservas devuelve null cuando el apartamento no existe")
    void obtenerReservasDevuelveNullCuandoApartamentoNoExiste() {

        List<Reserva> reservas = apartamentoService.obtenerReservas(999999L);

        assertNull(reservas);
    }

}
