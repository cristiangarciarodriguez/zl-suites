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

/**
 * Controlador REST encargado de gestionar los {@link Apartamento apartamentos}
 * de la aplicación.
 *
 * Desde este controlador se pueden crear, buscar, actualizar y eliminar
 * apartamentos.
 *
 * También permite consultar las {@link Reserva reservas} asociadas a un
 * apartamento.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see Apartamento
 * @see Reserva
 */
@RestController
@RequestMapping("/api/v1/apartamentos")
public class ApartamentoController {

    @Autowired
    private ApartamentoService apartamentoService;

    /**
     * Obtiene todos los apartamentos registrados.
     *
     * @return lista con todos los {@link Apartamento apartamentos}
     */
    @GetMapping
    public List<Apartamento> obtenerTodos() {
        return apartamentoService.obtenerTodos();
    }

    /**
     * Busca un apartamento a partir de su identificador.
     *
     * @param id identificador del apartamento
     * @return apartamento encontrado o respuesta {@code 404 NOT FOUND} si no
     * existe
     */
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

    /**
     * Busca un apartamento a partir de su número.
     *
     * @param numero número del apartamento
     * @return apartamento encontrado o respuesta {@code 404 NOT FOUND} si no
     * existe
     */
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

    /**
     * Guarda/Crea un nuevo apartamento en la aplicación.
     *
     * @param apartamento apartamento que se quiere guardar
     * @return apartamento guardado
     */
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

    /**
     * Actualiza los datos de un apartamento existente.
     *
     * @param id identificador del apartamento
     * @param apartamento nuevos datos del apartamento
     * @return apartamento actualizado o respuesta {@code 404 NOT FOUND} si no
     * existe
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarApartamento(@PathVariable Long id, @RequestBody Apartamento apartamento) {
        ResponseEntity<?> respuesta;
        try {
            Apartamento apartamentoActualizado = apartamentoService.actualizarApartamento(id, apartamento);
            if (apartamentoActualizado != null) {
                respuesta = ResponseEntity.ok(apartamentoActualizado);
            } else {
                respuesta = ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            respuesta = ResponseEntity.badRequest().body(e.getMessage());
        }
        return respuesta;
    }

    /**
     * Obtiene las reservas asociadas a un apartamento.
     *
     * @param id identificador del apartamento
     * @return lista de {@link Reserva reservas} del apartamento
     */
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

    /**
     * Elimina un apartamento de la aplicación.
     *
     * Si el apartamento tiene reservas asociadas, se devuelve una respuesta
     * {@code 400 BAD REQUEST} con el mensaje de error correspondiente.
     *
     * @param id identificador del apartamento
     * @return respuesta HTTP con el resultado de la operación
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarApartamento(@PathVariable Long id) {
        Apartamento apartamento = apartamentoService.obtenerPorId(id);
        ResponseEntity<String> respuesta;

        if (apartamento != null) {
            // Si ocurre un error al eliminar,
            // devuelvo el mensaje como respuesta HTTP.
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
