package com.zl.zlsuitesapi.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zl.zlsuitesapi.model.Cliente;
import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.repository.ClienteRepository;
import com.zl.zlsuitesapi.service.ClienteService;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Override
    public List<Cliente> obtenerTodos() {
        return clienteRepository.findAllByOrderByNombreAsc();
    }

    @Override
    public Cliente obtenerPorId(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }

    @Override
    public Cliente guardarCliente(Cliente cliente) {
        validarDatosUnicos(cliente, null);
        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente actualizarCliente(Long id, Cliente cliente) {
        Cliente clienteActualizado = obtenerPorId(id);

        if (clienteActualizado != null) {
            validarDatosUnicos(cliente, id);

            clienteActualizado.setNombre(cliente.getNombre());
            clienteActualizado.setEmail(cliente.getEmail());
            clienteActualizado.setTelefono(cliente.getTelefono());

            clienteRepository.save(clienteActualizado);
        }
        return clienteActualizado;
    }

    @Override
    public void eliminarCliente(Long id) {
        Cliente cliente = obtenerPorId(id);
        if (!cliente.getReservas().isEmpty()) {
            throw new IllegalArgumentException(
                    "No se puede eliminar un cliente con reservas asociadas"
            );
        }
        clienteRepository.deleteById(id);
    }

    private void validarDatosUnicos(Cliente cliente, Long idClienteActual) {

        Cliente clienteConTelefono = clienteRepository.findByTelefono(cliente.getTelefono());
        Cliente clienteConEmail = clienteRepository.findByEmail(cliente.getEmail());

        if (clienteConTelefono != null) {

            if (idClienteActual == null || !clienteConTelefono.getId().equals(idClienteActual)) {
                throw new IllegalArgumentException("Ya existe un cliente con ese teléfono");
            }
        }

        if (clienteConEmail != null) {

            if (idClienteActual == null || !clienteConEmail.getId().equals(idClienteActual)) {
                throw new IllegalArgumentException("Ya existe un cliente con ese email");
            }
        }
    }

    @Override
    public List<Reserva> obtenerReservas(Long id) {
        Cliente cliente = obtenerPorId(id);
        List<Reserva> reservas = null;

        if (cliente != null) {
            reservas = cliente.getReservas();
        }

        return reservas;
    }

}
