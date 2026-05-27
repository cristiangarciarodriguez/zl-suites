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
import com.zl.zlsuitesapi.model.Cliente;
import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.model.ServicioExtra;
import com.zl.zlsuitesapi.service.ReservaService;

/**
 * Controlador REST encargado de gestionar las {@link Reserva reservas} de la
 * aplicación.
 *
 * Desde este controlador se pueden crear, buscar, actualizar y eliminar
 * reservas, además de consultar reservas por cliente o apartamento.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see Reserva
 * @see Cliente
 * @see Apartamento
 * @see ServicioExtra
 */
@RestController
@RequestMapping("/api/v1/reservas")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    /**
     * Obtiene todas las reservas registradas.
     *
     * @return lista con todas las {@link Reserva reservas}
     */
    @GetMapping
    public List<Reserva> obtenerTodas() {
        return reservaService.obtenerTodas();
    }

    /**
     * Busca una reserva a partir de su identificador.
     *
     * @param id identificador de la reserva
     * @return reserva encontrada o respuesta {@code 404 NOT FOUND} si no existe
     */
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

    /**
     * Guarda una nueva reserva en la aplicación.
     *
     * @param reserva reserva que se quiere guardar
     * @return reserva guardada o respuesta {@code 400 BAD REQUEST} si los datos
     * son inválidos
     */
    @PostMapping
    public ResponseEntity<?> crearReserva(@RequestBody Reserva reserva) {
        ResponseEntity<?> respuesta;

        try {
            reserva = reservaService.guardarReserva(reserva);
            respuesta = ResponseEntity.ok(reserva);
        } catch (IllegalArgumentException e) {
            respuesta = ResponseEntity.badRequest().body(e.getMessage());
        }
        return respuesta;
    }

    /**
     * Actualiza los datos de una reserva existente.
     *
     * @param id identificador de la reserva
     * @param reserva nuevos datos de la reserva
     * @return reserva actualizada o respuesta {@code 404 NOT FOUND} si no
     * existe
     */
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

    /**
     * Elimina una reserva de la aplicación.
     *
     * @param id identificador de la reserva
     * @return respuesta vacía si la eliminación se realiza correctamente
     */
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
