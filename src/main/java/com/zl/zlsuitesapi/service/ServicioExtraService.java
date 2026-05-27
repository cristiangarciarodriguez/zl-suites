package com.zl.zlsuitesapi.service;

import java.util.List;

import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.model.ServicioExtra;

/**
 * Servicio encargado de gestionar los {@link ServicioExtra servicios extra} de
 * la aplicación.
 *
 * Desde aquí se pueden guardar, buscar, actualizar y eliminar servicios extra.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see ServicioExtra
 * @see Reserva
 */
public interface ServicioExtraService {

    List<ServicioExtra> obtenerTodos();

    ServicioExtra obtenerPorId(Long id);

    ServicioExtra guardarServicio(ServicioExtra servicioExtra);

    ServicioExtra actualizarServicio(Long id, ServicioExtra servicio);

    void eliminarServicio(Long id);
}
