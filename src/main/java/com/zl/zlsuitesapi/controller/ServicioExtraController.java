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

import com.zl.zlsuitesapi.model.ServicioExtra;
import com.zl.zlsuitesapi.service.ServicioExtraService;

@RestController
@RequestMapping("/api/v1/servicios")
public class ServicioExtraController {

    @Autowired
    private ServicioExtraService servicioExtraService;

    //Obtener todos los servicios extra
    @GetMapping
    public List<ServicioExtra> obtenerTodos() {
        return servicioExtraService.obtenerTodos();
    }

    //Obtener servico especifico por id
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

    //Crear nuevo servicio
    @PostMapping
    public ServicioExtra crearServicio(@RequestBody ServicioExtra servicio) {
        return servicioExtraService.guardarServicio(servicio);
    }

    // Actualizar cliente
    @PutMapping("/{id}")
    public ResponseEntity<ServicioExtra> actualizarServicio(@PathVariable Long id, @RequestBody ServicioExtra servicio) {

        ServicioExtra servicioActualizado = servicioExtraService.actualizarServicio(id, servicio);

        ResponseEntity<ServicioExtra> respuesta;

        if (servicioActualizado != null) {
            respuesta = ResponseEntity.ok(servicioActualizado);
        } else {
            respuesta = ResponseEntity.notFound().build();
        }
        return respuesta;
    }

    // Eliminar cliente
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
