package com.zl.zlsuitesapi.service;

import java.util.List;

import com.zl.zlsuitesapi.model.Cliente;
import com.zl.zlsuitesapi.model.Reserva;

/**
 * Servicio encargado de gestionar los {@link Cliente clientes} de la aplicación.
 *
 * Desde aquí se pueden guardar, buscar, actualizar y eliminar clientes, además
 * de consultar sus {@link Reserva reservas}.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see Cliente
 * @see Reserva
 */
public interface ClienteService {

    List<Cliente> obtenerTodos();

    Cliente obtenerPorId(Long id);

    Cliente guardarCliente(Cliente cliente);

    Cliente actualizarCliente(Long id, Cliente cliente);

    List<Reserva> obtenerReservas(Long id);

    void eliminarCliente(Long id);
}
