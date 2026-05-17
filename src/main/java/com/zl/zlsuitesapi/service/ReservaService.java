package com.zl.zlsuitesapi.service;

import java.util.List;

import com.zl.zlsuitesapi.model.Reserva;

public interface ReservaService {

    List<Reserva> obtenerTodas();

    Reserva obtenerPorId(Long id);

    Reserva guardarReserva(Reserva reserva);

    Reserva actualizarReserva(Long id, Reserva reserva);

    void eliminarReserva(Long id);

    double calcularPrecioTotal(Reserva reserva);

    long calcularNumeroNoches(Reserva reserva);

    void validarReserva(Reserva reserva, Long idReservaActual);

    boolean comprobarDisponibilidad(Reserva reserva, Long idReservaActual);

    List<Reserva> obtenerReservasPorCliente(Long clienteId);

    List<Reserva> obtenerReservasPorApartamento(Integer numeroApartamento);
}
