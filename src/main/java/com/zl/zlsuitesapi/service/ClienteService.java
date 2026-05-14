package com.zl.zlsuitesapi.service;

import java.util.List;

import com.zl.zlsuitesapi.entity.Cliente;

public interface ClienteService {

    List<Cliente> obtenerTodos();

    Cliente obtenerPorId(Long id);

    Cliente guardarCliente(Cliente cliente);

    Cliente actualizarCliente(Long id, Cliente cliente);

    void eliminarCliente(Long id);
}
