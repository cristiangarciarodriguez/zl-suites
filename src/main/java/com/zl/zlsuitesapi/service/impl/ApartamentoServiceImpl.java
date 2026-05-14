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
        apartamentoRepository.deleteById(id);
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
