package com.zl.zlsuitesapi.service;

import java.util.List;

import com.zl.zlsuitesapi.model.Cliente;
import com.zl.zlsuitesapi.model.Reserva;

public interface ClienteService {

    List<Cliente> obtenerTodos();

    Cliente obtenerPorId(Long id);

    Cliente guardarCliente(Cliente cliente);

    Cliente actualizarCliente(Long id, Cliente cliente);

    List<Reserva> obtenerReservas (Long id);

    void eliminarCliente(Long id);
}
