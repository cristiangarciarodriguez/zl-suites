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

import com.zl.zlsuitesapi.model.Cliente;
import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.service.ClienteService;

import jakarta.transaction.Transactional;

@SpringBootTest
@Transactional
public class ClienteServiceImplTest {

    @Autowired
    private ClienteService clienteService;
    private Cliente cliente;

    @BeforeEach
    void inicializar() {
        cliente = new Cliente("Cristian", "prueba-alta@example.invalid", "TEST-001");
    }

    @Test
    @DisplayName("Obtener todos devuelve una lista no nula")
    void obtenerTodosDevuelveListaNoNula() {

        List<Cliente> clientes = clienteService.obtenerTodos();

        assertNotNull(clientes);
    }

    @Test
    @DisplayName("Obtener por id devuelve el cliente cuando existe")
    void obtenerPorIdDevuelveClienteSiExiste() {
        Cliente guardado = clienteService.guardarCliente(cliente);
        Cliente encontrado = clienteService.obtenerPorId(guardado.getId());

        assertNotNull(encontrado);
        assertEquals(guardado.getId(), encontrado.getId());
        assertEquals("Cristian", encontrado.getNombre());
        clienteService.eliminarCliente(guardado.getId());
    }

    @Test
    @DisplayName("Obtener por id devuelve null cuando el cliente no existe")
    void obtenerPorIdDevuelveNullCuandoClienteNoExiste() {
        Cliente encontrado = clienteService.obtenerPorId(999999L);

        assertNull(encontrado);

    }

    @Test
    @DisplayName("Guardar cliente guarda correctamente los datos")
    void guardarClienteGuardaCorrectamente() {

        Cliente guardado = clienteService.guardarCliente(cliente);

        assertNotNull(guardado);
        assertEquals("Cristian", guardado.getNombre());
        assertEquals("prueba-alta@example.invalid", guardado.getEmail());
        assertEquals("TEST-001", guardado.getTelefono());

        clienteService.eliminarCliente(guardado.getId());
    }

    @Test
    @DisplayName("Actualizar cliente modifica correctamente los datos")
    void actualizarClienteModificaCorrectamenteLosDatos() {

        Cliente guardado = clienteService.guardarCliente(cliente);
        Cliente nuevosDatos = new Cliente("Pepe", "prueba-edicion@example.invalid", "TEST-002");
        Cliente actualizado = clienteService.actualizarCliente(guardado.getId(), nuevosDatos);

        assertNotNull(actualizado);
        assertEquals("Pepe", actualizado.getNombre());
        assertEquals("prueba-edicion@example.invalid", actualizado.getEmail());
        assertEquals("TEST-002", actualizado.getTelefono());

        clienteService.eliminarCliente(actualizado.getId());
    }

    @Test
    @DisplayName("Eliminar cliente elimina correctamente el cliente")
    void eliminarClienteEliminaCorrectamente() {

        Cliente guardado = clienteService.guardarCliente(cliente);
        clienteService.eliminarCliente(guardado.getId());
        Cliente encontrado = clienteService.obtenerPorId(guardado.getId());

        assertNull(encontrado);
    }

    @Test
    @DisplayName("Obtener reservas devuelve una lista no nula cuando el cliente existe")
    void obtenerReservasDevuelveListaNoNula() {

        Cliente guardado = clienteService.guardarCliente(cliente);
        List<Reserva> reservas = clienteService.obtenerReservas(guardado.getId());

        assertNotNull(reservas);

        clienteService.eliminarCliente(guardado.getId());
    }

    @Test
    @DisplayName("Obtener reservas devuelve null cuando el cliente no existe")
    void obtenerReservasDevuelveNullCuandoClienteNoExiste() {

        List<Reserva> reservas = clienteService.obtenerReservas(999999L);

        assertNull(reservas);
    }
}
