package com.zl.zlsuitesapi.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zl.zlsuitesapi.model.Cliente;
import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.repository.ClienteRepository;
import com.zl.zlsuitesapi.service.ClienteService;

/**
 * Implementación del servicio de {@link Cliente}.
 *
 * Esta clase contiene la lógica para guardar, actualizar, eliminar y consultar
 * clientes en la base de datos.
 *
 * También valida y controla que no se repitan datos únicos como el email o el
 * teléfono.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see ClienteService
 * @see Cliente
 * @see Reserva
 */
@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    /**
     * Obtiene todos los clientes registrados en la aplicación.
     *
     * @return lista con todos los {@link Cliente clientes}
     */
    @Override
    public List<Cliente> obtenerTodos() {
        return clienteRepository.findAllByOrderByNombreAsc();
    }

    /**
     * Busca un cliente a partir de su identificador único.
     *
     * @param id identificador del cliente
     * @return cliente encontrado o {@code null} si no existe
     */
    @Override
    public Cliente obtenerPorId(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }

    /**
     * Guarda un nuevo cliente después de comprobar que sus datos únicos no
     * estén repetidos.
     *
     * @param cliente cliente que se quiere guardar
     * @return cliente guardado en la base de datos
     */
    @Override
    public Cliente guardarCliente(Cliente cliente) {
        validarDatosUnicos(cliente, null);
        return clienteRepository.save(cliente);
    }

    /**
     * Actualiza los datos de un cliente existente.
     *
     * Antes de actualizarlo se comprueba que el nuevo email y el nuevo teléfono
     * no pertenezcan a otro cliente.
     *
     * @param id identificador del cliente que se quiere actualizar
     * @param cliente nuevos datos del cliente
     * @return cliente actualizado o {@code null} si no existe
     */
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

    /**
     * Elimina un cliente si no tiene {@link Reserva reservas} asociadas.
     *
     * Si el cliente tiene reservas, se lanza una excepción para evitar borrar
     * datos relacionados.
     *
     * @param id identificador del cliente que se quiere eliminar
     * @throws IllegalArgumentException si el cliente tiene reservas asociadas
     */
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

    /**
     * Comprueba que el email y el teléfono del cliente no estén repetidos en
     * otro cliente.
     *
     * Este método se usa tanto al un cliente nuevo y al actualizar uno
     * existente.
     *
     * @param cliente cliente cuyos datos se van a comprobar
     * @param idClienteActual identificador del cliente actual, o {@code null}
     * si se está creando un cliente nuevo
     * @throws IllegalArgumentException si el email o el teléfono ya existen
     */
    private void validarDatosUnicos(Cliente cliente, Long idClienteActual) {
        if (cliente.getNombre() == null || cliente.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (cliente.getTelefono() == null || cliente.getTelefono().isBlank()) {
            throw new IllegalArgumentException("El teléfono es obligatorio");
        }

        if (cliente.getEmail() == null || cliente.getEmail().isBlank()) {
            throw new IllegalArgumentException("El email es obligatorio");
        }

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

    /**
     * Obtiene las reservas asociadas a un cliente.
     *
     * @param id identificador del cliente
     * @return lista de {@link Reserva reservas} del cliente, o {@code null} si
     * el cliente no existe
     */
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
