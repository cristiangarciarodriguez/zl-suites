package com.zl.zlsuitesapi.service;

import java.util.List;

import com.zl.zlsuitesapi.model.Apartamento;
import com.zl.zlsuitesapi.model.Cliente;
import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.model.ServicioExtra;

/**
 * Servicio encargado de gestionar las {@link Reserva reservas} de la
 * aplicación.
 *
 * Desde aquí se pueden crear, buscar, actualizar y eliminar reservas, además de
 * comprobar disponibilidad y calcular precios de estancia.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see Reserva
 * @see Cliente
 * @see Apartamento
 * @see ServicioExtra
 */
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
