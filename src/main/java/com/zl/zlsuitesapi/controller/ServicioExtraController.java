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
import com.zl.zlsuitesapi.model.ServicioExtra;
import com.zl.zlsuitesapi.service.ServicioExtraService;

/**
 * Controlador REST encargado de gestionar los
 * {@link ServicioExtra servicios extra} de la aplicación.
 *
 * Desde este controlador se pueden crear, buscar, actualizar y eliminar
 * servicios extra asociados a las {@link Reserva reservas}.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see ServicioExtra
 * @see Reserva
 */
@RestController
@RequestMapping("/api/v1/servicios")
public class ServicioExtraController {

    @Autowired
    private ServicioExtraService servicioExtraService;

    /**
     * Obtiene todos los servicios extra registrados.
     *
     * @return lista con todos los {@link ServicioExtra servicios extra}
     */
    @GetMapping
    public List<ServicioExtra> obtenerTodos() {
        return servicioExtraService.obtenerTodos();
    }

    /**
     * Busca un servicio extra a partir de su identificador.
     *
     * @param id identificador del servicio extra
     * @return servicio encontrado o respuesta {@code 404 NOT FOUND} si no
     * existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<ServicioExtra> obtenerPorId(@PathVariable Long id) {
        ServicioExtra servicio = servicioExtraService.obtenerPorId(id);

        ResponseEntity<ServicioExtra> respuesta;

        if (servicio != null) {
            respuesta = ResponseEntity.ok(servicio);
        } else {
            respuesta = ResponseEntity.notFound().build();
        }
        return respuesta;
    }

    /**
     * Guarda/Crea un nuevo servicio extra en la aplicación.
     *
     * @param servicio servicio extra que se quiere guardar
     * @return servicio guardado
     */
    @PostMapping
    public ResponseEntity<?> crearServicio(@RequestBody ServicioExtra servicio) {
        ResponseEntity<?> respuesta;
        try {
            servicio = servicioExtraService.guardarServicio(servicio);
            respuesta = ResponseEntity.ok(servicio);

        } catch (IllegalArgumentException e) {
            respuesta = ResponseEntity.badRequest().body(e.getMessage());
        }
        return respuesta;
    }

    /**
     * Actualiza los datos de un servicio extra existente.
     *
     * @param id identificador del servicio extra
     * @param servicio nuevos datos del servicio
     * @return servicio actualizado o respuesta {@code 404 NOT FOUND} si no
     * existe
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarServicio(@PathVariable Long id, @RequestBody ServicioExtra servicio) {
        ResponseEntity<?> respuesta;
        try {
            ServicioExtra servicioActualizado = servicioExtraService.actualizarServicio(id, servicio);
            if (servicioActualizado != null) {
                respuesta = ResponseEntity.ok(servicioActualizado);
            } else {
                respuesta = ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            respuesta = ResponseEntity.badRequest().body(e.getMessage());
        }
        return respuesta;
    }

    /**
     * Elimina un servicio extra de la aplicación.
     *
     * @param id identificador del servicio extra
     * @return respuesta vacía si la eliminación se realiza correctamente
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarServicio(@PathVariable Long id) {

        ServicioExtra servicio = servicioExtraService.obtenerPorId(id);
        ResponseEntity<String> respuesta;

        if (servicio != null) {
            try {
                servicioExtraService.eliminarServicio(id);
                respuesta = ResponseEntity.ok("Servicio eliminado correctamente");
            } catch (Exception e) {
                respuesta = ResponseEntity.badRequest()
                        .body("No se puede eliminar un servicio aosciado a reservas");
            }
        } else {
            respuesta = ResponseEntity.notFound().build();
        }
        return respuesta;
    }
}
