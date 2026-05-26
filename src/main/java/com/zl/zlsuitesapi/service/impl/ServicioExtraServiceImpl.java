package com.zl.zlsuitesapi.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zl.zlsuitesapi.model.ServicioExtra;
import com.zl.zlsuitesapi.repository.ServicioExtraRepository;
import com.zl.zlsuitesapi.service.ServicioExtraService;

@Service
public class ServicioExtraServiceImpl implements ServicioExtraService {

    @Autowired
    private ServicioExtraRepository servicioExtraRepository;

    @Override
    public List<ServicioExtra> obtenerTodos() {
        return servicioExtraRepository.findAll();
    }

    @Override
    public ServicioExtra obtenerPorId(Long id) {
        return servicioExtraRepository.findById(id).orElse(null);

    }

    @Override
    public ServicioExtra guardarServicio(ServicioExtra servicioExtra) {
        return servicioExtraRepository.save(servicioExtra);
    }

    @Override
    public ServicioExtra actualizarServicio(Long id, ServicioExtra servicio) {
        ServicioExtra servicioActualizado = obtenerPorId(id);

        if (servicioActualizado != null) {
            servicioActualizado.setNombre(servicio.getNombre());
            servicioActualizado.setPrecio(servicio.getPrecio());

            servicioExtraRepository.save(servicioActualizado);
        }
        return servicioActualizado;
    }

    @Override
    public void eliminarServicio(Long id) {
        servicioExtraRepository.deleteById(id);
    }

}
