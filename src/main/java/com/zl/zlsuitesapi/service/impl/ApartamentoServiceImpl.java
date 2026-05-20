package com.zl.zlsuitesapi.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zl.zlsuitesapi.model.Apartamento;
import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.repository.ApartamentoRepository;
import com.zl.zlsuitesapi.service.ApartamentoService;

@Service
public class ApartamentoServiceImpl implements ApartamentoService {

    @Autowired
    private ApartamentoRepository apartamentoRepository;

    @Override
    public List<Apartamento> obtenerTodos() {
        return apartamentoRepository.findAll();
    }

    @Override
    public Apartamento obtenerPorId(Long id) {
        return apartamentoRepository.findById(id).orElse(null);
    }

    @Override
    public Apartamento guardarApartamento(Apartamento apartamento) {

        Apartamento apartamentoEncontrado = apartamentoRepository.findByNumero(apartamento.getNumero());

        if (apartamentoEncontrado != null) {
            throw new IllegalArgumentException("Ya existe un apartamento con ese número");
        }

        return apartamentoRepository.save(apartamento);
    }

    @Override
    public Apartamento actualizarApartamento(Long id, Apartamento apartamento) {
        Apartamento apartamentoActualizado = obtenerPorId(id);

        if (apartamentoActualizado != null) {
            apartamentoActualizado.setNumero(apartamento.getNumero());
            apartamentoActualizado.setCapacidad(apartamento.getCapacidad());
            apartamentoActualizado.setPrecioNoche(apartamento.getPrecioNoche());

            apartamentoRepository.save(apartamentoActualizado);
        }
        return apartamentoActualizado;
    }

    @Override
    public Apartamento obtenerPorNumero(Integer numero) {
        return apartamentoRepository.findByNumero(numero);
    }

    @Override
    public void eliminarApartamento(Long id) {
        Apartamento apartamento = obtenerPorId(id);
        if (apartamento.getReservas().isEmpty()) {
            apartamentoRepository.deleteById(id);
        } else {
            throw new IllegalArgumentException(
                    "No se puede eliminar un apartamento con reservas"
            );
        }
    }

    @Override
    public List<Reserva> obtenerReservas(Long id) {
        Apartamento apartamento = obtenerPorId(id);
        List<Reserva> reservas = null;

        if (apartamento != null) {
            reservas = apartamento.getReservas();
        }

        return reservas;
    }

}
