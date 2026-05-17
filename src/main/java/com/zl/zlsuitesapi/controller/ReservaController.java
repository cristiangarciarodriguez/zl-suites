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

import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.repository.ReservaRepository;
import com.zl.zlsuitesapi.service.ReservaService;

@RestController
@RequestMapping("/api/v1/reservas")
public class ReservaController {

    private final ReservaRepository reservaRepository;
    @Autowired
    private ReservaService reservaService;

    ReservaController(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    //Obtener todas las reservas
    @GetMapping
    public List<Reserva> obtenerTodas() {
        return reservaService.obtenerTodas();
    }

    //Obtener reserva por id
    @GetMapping("/{id}")
    public ResponseEntity<Reserva> obtenerPorId(@PathVariable Long id) {
        Reserva reserva = reservaService.obtenerPorId(id);

        ResponseEntity<Reserva> respuesta;

        if (reserva != null) {
            respuesta = ResponseEntity.ok(reserva);
        } else {
            respuesta = ResponseEntity.notFound().build();
        }
        return respuesta;
    }

    // Obtener reservas de un cliente
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Reserva>> obtenerReservasPorIdCliente(@PathVariable Long clienteId) {
        List<Reserva> reservas = reservaService.obtenerReservasPorCliente(clienteId);
        ResponseEntity<List<Reserva>> respuesta;

        if (!reservas.isEmpty()) {
            respuesta = ResponseEntity.ok(reservas);
        } else {
            respuesta = ResponseEntity.notFound().build();
        }
        return respuesta;
    }

    // Obtener reservas de un apartamento
    @GetMapping("/apartamento/{numApartamento}")
    public ResponseEntity<List<Reserva>> obtenerReservasPorApartamento(@PathVariable Integer numApartamento) {
        List<Reserva> reservas = reservaService.obtenerReservasPorApartamento(numApartamento);
        ResponseEntity<List<Reserva>> respuesta;

        if (!reservas.isEmpty()) {
            respuesta = ResponseEntity.ok(reservas);
        } else {
            respuesta = ResponseEntity.notFound().build();
        }
        return respuesta;
    }

    // Crear reserva
    @PostMapping
    public ResponseEntity<?> crearReserva(@RequestBody Reserva reserva) {
        ResponseEntity<?> respuesta;

        try {
            reservaService.guardarReserva(reserva);
            respuesta = ResponseEntity.ok(reserva);
        } catch (IllegalArgumentException e) {
            respuesta = ResponseEntity.badRequest().body(e.getMessage());
        }
        return respuesta;
    }

    // Actualizar reserva
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarReserva(@PathVariable Long id, @RequestBody Reserva reserva) {
        ResponseEntity<?> respuesta;
        try {
            Reserva reservaActualizada = reservaService.actualizarReserva(id, reserva);
            if (reservaActualizada != null) {
                respuesta = ResponseEntity.ok(reservaActualizada);
            } else {
                respuesta = ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            respuesta = ResponseEntity.badRequest().body(e.getMessage());
        }
        return respuesta;
    }

    //Eliminar reserva
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarReserva(@PathVariable Long id) {
        Reserva reserva = reservaService.obtenerPorId(id);
        ResponseEntity<String> respuesta;

        if (reserva != null) {
            reservaService.eliminarReserva(id);
            respuesta = ResponseEntity.ok("Reserva eliminada correctamente");
        } else {
            respuesta = ResponseEntity.notFound().build();
        }
        return respuesta;
    }

}
