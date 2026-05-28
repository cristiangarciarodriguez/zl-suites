package com.zl.zlsuitesapi.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.model.ServicioExtra;
import com.zl.zlsuitesapi.repository.ServicioExtraRepository;
import com.zl.zlsuitesapi.service.ServicioExtraService;

/**
 * Implementación del servicio de {@link ServicioExtra}.
 *
 * Esta clase contiene la lógica necesaria para gestionar los servicios extra de
 * la aplicación.
 *
 * Desde aquí se pueden guardar, buscar, actualizar y eliminar servicios
 * adicionales asociados a las {@link Reserva reservas}.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see ServicioExtraService
 * @see ServicioExtra
 * @see Reserva
 */
@Service
public class ServicioExtraServiceImpl implements ServicioExtraService {

    @Autowired
    private ServicioExtraRepository servicioExtraRepository;

    /**
     * Obtiene todos los servicios extra registrados.
     *
     * @return lista con todos los {@link ServicioExtra servicios extra}
     */
    @Override
    public List<ServicioExtra> obtenerTodos() {
        return servicioExtraRepository.findAll();
    }

    /**
     * Busca un servicio extra a partir de su identificador.
     *
     * @param id identificador del servicio extra
     * @return servicio encontrado o {@code null} si no existe
     */
    @Override
    public ServicioExtra obtenerPorId(Long id) {
        return servicioExtraRepository.findById(id).orElse(null);
    }

    /**
     * Guarda un nuevo servicio extra en la base de datos.
     *
     * @param servicioExtra servicio extra que se quiere guardar
     * @return servicio guardado
     */
    @Override
    public ServicioExtra guardarServicio(ServicioExtra servicioExtra) {
        validarDatosBasicos(servicioExtra);
        return servicioExtraRepository.save(servicioExtra);
    }

    /**
     * Actualiza los datos de un servicio extra existente.
     *
     * @param id identificador del servicio extra
     * @param servicio nuevos datos del servicio
     * @return servicio actualizado o {@code null} si no existe
     */
    @Override
    public ServicioExtra actualizarServicio(Long id, ServicioExtra servicio) {
        ServicioExtra servicioActualizado = obtenerPorId(id);
        validarDatosBasicos(servicio);

        if (servicioActualizado != null) {
            servicioActualizado.setNombre(servicio.getNombre());
            servicioActualizado.setPrecio(servicio.getPrecio());

            servicioExtraRepository.save(servicioActualizado);
        }
        return servicioActualizado;
    }

    /**
     * Elimina un servicio extra de la aplicación.
     *
     * @param id identificador del servicio extra
     */
    @Override
    public void eliminarServicio(Long id) {
        servicioExtraRepository.deleteById(id);
    }

    private void validarDatosBasicos(ServicioExtra servicio) {

        if (servicio.getNombre() == null || servicio.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre del servicio es obligatorio");
        }

        if (servicio.getPrecio() == null || servicio.getPrecio() <= 0) {
            throw new IllegalArgumentException("El precio del servicio debe ser mayor que 0");
        }
    }
}
