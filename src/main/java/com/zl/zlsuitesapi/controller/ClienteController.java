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

    //Obtener tarea especifica por id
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

    //Crear nuevo cliente
    @PostMapping
    public Cliente crearCliente(@RequestBody Cliente cliente) {
        return clienteService.guardarCliente(cliente);
    }

    // Actualizar cliente
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizarCliente(@PathVariable Long id, @RequestBody Cliente cliente) {

        Cliente clienteActualizado = clienteService.actualizarCliente(id, cliente);

        ResponseEntity<Cliente> respuesta;

        if (clienteActualizado != null) {
            respuesta = ResponseEntity.ok(clienteActualizado);
        } else {
            respuesta = ResponseEntity.notFound().build();
        }
        return respuesta;
    }

    // Eliminar clienteƒ
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarCliente(@PathVariable Long id) {

        Cliente cliente = clienteService.obtenerPorId(id);

        ResponseEntity<String> respuesta;

        if (cliente != null) {
            clienteService.eliminarCliente(id);
            respuesta = ResponseEntity.ok("Cliente eliminado correctamente");
        } else {
            respuesta = ResponseEntity.notFound().build();
        }

        return respuesta;
    }
}
