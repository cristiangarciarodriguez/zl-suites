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

import com.zl.zlsuitesapi.model.Apartamento;
import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.service.ApartamentoService;

@RestController
@RequestMapping("/api/v1/apartamentos")
public class ApartamentoController {

    @Autowired
    private ApartamentoService apartamentoService;

    //Obtener todos los apartamentos
    @GetMapping
    public List<Apartamento> obtenerTodos() {
        return apartamentoService.obtenerTodos();
    }

    // Obtener apartamento por id
    @GetMapping("/{id}")
    public ResponseEntity<Apartamento> obtenerPorId(@PathVariable Long id) {
        Apartamento apartamento = apartamentoService.obtenerPorId(id);

        ResponseEntity<Apartamento> respuesta;

        if (apartamento != null) {
            respuesta = ResponseEntity.ok(apartamento);
        } else {
            respuesta = ResponseEntity.notFound().build();
        }
        return respuesta;
    }

    // Obtener apartamento por numero
    @GetMapping("/numero/{numero}")
    public ResponseEntity<Apartamento> obtenerPorNumero(@PathVariable Integer numero) {
        Apartamento apartamento = apartamentoService.obtenerPorNumero(numero);

        ResponseEntity<Apartamento> respuesta;

        if (apartamento != null) {
            respuesta = ResponseEntity.ok(apartamento);
        } else {
            respuesta = ResponseEntity.notFound().build();
        }
        return respuesta;
    }

    // Crear nuevo apartamento
    @PostMapping
    public ResponseEntity<?> crearApartamento(@RequestBody Apartamento apartamento) {

        ResponseEntity<?> respuesta;

        try {
            apartamento = apartamentoService.guardarApartamento(apartamento);
            respuesta = ResponseEntity.ok(apartamento);
        } catch (IllegalArgumentException e) {
            respuesta = ResponseEntity.badRequest().body(e.getMessage());
        }
        return respuesta;
    }

    // Actualizar apartamento
    @PutMapping("/{id}")
    public ResponseEntity<Apartamento> actualizarCliente(@PathVariable Long id, @RequestBody Apartamento apartamento) {

        Apartamento apartamentoActualizado = apartamentoService.actualizarApartamento(id, apartamento);

        ResponseEntity<Apartamento> respuesta;

        if (apartamentoActualizado != null) {
            respuesta = ResponseEntity.ok(apartamentoActualizado);
        } else {
            respuesta = ResponseEntity.notFound().build();
        }
        return respuesta;
    }

    //Obtener reservas de un apartamento
    @GetMapping("/{id}/reservas")
    public ResponseEntity<List<Reserva>> obtenerReservas(@PathVariable Long id) {
        List<Reserva> reservas = apartamentoService.obtenerReservas(id);
        ResponseEntity<List<Reserva>> respuesta;

        if (reservas != null) {
            respuesta = ResponseEntity.ok(reservas);
        } else {
            respuesta = ResponseEntity.notFound().build();
        }
        return respuesta;
    }

    // Eliminar apartamento
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarApartamento(@PathVariable Long id) {
        Apartamento apartamento = apartamentoService.obtenerPorId(id);
        ResponseEntity<String> respuesta;

        if (apartamento != null) {
            // Intento eliminar el apartamento.
            // Si no se puede eliminar, recojo la excepción lanzada
            // por el service y devuelvo el mensaje como respuesta HTTP.
            try {
                apartamentoService.eliminarApartamento(id);
                respuesta = ResponseEntity.ok("Apartamento eliminado con éxito");
            } catch (IllegalArgumentException e) {
                respuesta = ResponseEntity.badRequest().body(e.getMessage());
            }
        } else {
            respuesta = ResponseEntity.notFound().build();
        }
        return respuesta;
    }
}
