package com.zl.zlsuitesapi.service;

import java.util.List;

import com.zl.zlsuitesapi.model.Apartamento;
import com.zl.zlsuitesapi.model.Reserva;

/**
 * Servicio encargado de gestionar los {@link Apartamento apartamentos} de la
 * aplicación.
 *
 * Desde aquí se pueden guardar, buscar, actualizar y eliminar apartamentos,
 * además de consultar sus {@link Reserva reservas}.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see Apartamento
 * @see Reserva
 */
public interface ApartamentoService {

    List<Apartamento> obtenerTodos();

    Apartamento obtenerPorId(Long id);

    Apartamento guardarApartamento(Apartamento apartamento);

    Apartamento actualizarApartamento(Long id, Apartamento apartamento);

    void eliminarApartamento(Long id);

    Apartamento obtenerPorNumero(Integer numero);

    List<Reserva> obtenerReservas(Long id);
}
