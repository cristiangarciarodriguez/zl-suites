package com.zl.zlsuitesapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zl.zlsuitesapi.model.Cliente;
import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.service.ClienteService;

/**
 * Controlador REST encargado de gestionar los {@link Cliente clientes} de la
 * aplicación.
 *
 * Desde este controlador se pueden realizar operaciones CRUD para crear,
 * buscar, actualizar y eliminar clientes.
 *
 * También permite consultar las {@link Reserva reservas} asociadas a un
 * cliente.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see Cliente
 * @see Reserva
 */
@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    /**
     * Obtiene todos los clientes registrados.
     *
     * @return lista con todos los {@link Cliente clientes}
     */
    @GetMapping
    public List<Cliente> obtenerTodos() {
        return clienteService.obtenerTodos();
    }

    /**
     * Busca un cliente a partir de su identificador.
     *
     * @param id identificador del cliente
     * @return cliente encontrado o respuesta {@code 404 NOT FOUND} si no existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerPorId(@PathVariable Long id) {
        Cliente cliente = clienteService.obtenerPorId(id);

        ResponseEntity<Cliente> respuesta;

        if (cliente != null) {
            respuesta = ResponseEntity.ok(cliente);
        } else {
            respuesta = ResponseEntity.notFound().build();
        }
        return respuesta;
    }

    /**
     * Obtiene las reservas asociadas a un cliente.
     *
     * @param id identificador del cliente
     * @return lista de {@link Reserva reservas} del cliente
     */
    @GetMapping("/{id}/reservas")
    public ResponseEntity<List<Reserva>> obtenerReservas(@PathVariable Long id) {
        List<Reserva> reservas = clienteService.obtenerReservas(id);
        ResponseEntity<List<Reserva>> respuesta;

        if (reservas != null) {
            respuesta = ResponseEntity.ok(reservas);
        } else {
            respuesta = ResponseEntity.notFound().build();
        }
        return respuesta;
    }

    /**
     * Guarda/Crea un nuevo cliente en la aplicación.
     *
     * @param cliente cliente que se quiere guardar
     * @return cliente guardado
     */
    @PostMapping
    public ResponseEntity<?> crearCliente(@RequestBody Cliente cliente) {
        ResponseEntity<?> respuesta;
        try {
            clienteService.guardarCliente(cliente);
            respuesta = ResponseEntity.ok(cliente);

        } catch (IllegalArgumentException e) {
            respuesta = ResponseEntity.badRequest().body(e.getMessage());
        }
        return respuesta;
    }

    /**
     * Actualiza los datos de un cliente existente.
     *
     * @param id identificador del cliente
     * @param cliente nuevos datos del cliente
     * @return cliente actualizado o respuesta {@code 404 NOT FOUND} si no
     * existe
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarCliente(@PathVariable Long id, @RequestBody Cliente cliente) {
        ResponseEntity<?> respuesta;

        try {

            Cliente clienteActualizado = clienteService.actualizarCliente(id, cliente);

            if (clienteActualizado != null) {
                respuesta = ResponseEntity.ok(clienteActualizado);
            } else {
                respuesta = ResponseEntity.notFound().build();
            }

        } catch (IllegalArgumentException e) {

            respuesta = ResponseEntity.badRequest().body(e.getMessage());
        }
        return respuesta;
    }

    /**
     * Elimina un cliente de la aplicación.
     *
     * @param id identificador del cliente que se quiere eliminar
     * @return respuesta vacía si se elimina correctamente
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarCliente(@PathVariable Long id) {

        Cliente cliente = clienteService.obtenerPorId(id);
        ResponseEntity<String> respuesta;

        if (cliente != null) {
            try {
                clienteService.eliminarCliente(id);
                respuesta = ResponseEntity.ok("Cliente eliminado correctamente");
            } catch (IllegalArgumentException e) {
                respuesta = ResponseEntity.badRequest().body(e.getMessage());
            }
        } else {
            respuesta = ResponseEntity.notFound().build();
        }
        return respuesta;
    }
}
