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

@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    //Obtener todos los clientes
    @GetMapping
    public List<Cliente> obtenerTodos() {
        return clienteService.obtenerTodos();
    }

    //Obtener cliente especifica por id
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

    //Obtener reservas de un cliente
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

    //Crear nuevo cliente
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

    // Actualizar cliente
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

    // Eliminar cliente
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
