package com.zl.zlsuitesapi.service;

import java.util.List;

import com.zl.zlsuitesapi.model.Apartamento;
import com.zl.zlsuitesapi.model.Reserva;

public interface ApartamentoService {

    List<Apartamento> obtenerTodos();

    Apartamento obtenerPorId(Long id);

    Apartamento guardarApartamento(Apartamento apartamento);

    Apartamento actualizarApartamento(Long id, Apartamento apartamento);

    void eliminarApartamento(Long id);

    Apartamento obtenerPorNumero(Integer numero);

    List<Reserva> obtenerReservas(Long id);
}
