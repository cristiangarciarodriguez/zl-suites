package com.zl.zlsuitesapi.service;

import java.util.List;

import com.zl.zlsuitesapi.model.ServicioExtra;

public interface ServicioExtraService {

    List<ServicioExtra> obtenerTodos();

    ServicioExtra obtenerPorId(Long id);

    ServicioExtra guardarServicio(ServicioExtra servicioExtra);

    ServicioExtra actualizarServicio(Long id, ServicioExtra servicio);

    void eliminarServicio(Long id);
}
