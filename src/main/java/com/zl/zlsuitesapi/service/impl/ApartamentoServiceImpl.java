package com.zl.zlsuitesapi.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zl.zlsuitesapi.model.Apartamento;
import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.repository.ApartamentoRepository;
import com.zl.zlsuitesapi.service.ApartamentoService;

/**
 * Implementación del servicio de {@link Apartamento}.
 *
 * Esta clase contiene la lógica necesaria para gestionar apartamentos y sus
 * {@link Reserva reservas} dentro de la aplicación.
 *
 * También controla operaciones como la búsqueda de apartamentos y la consulta
 * de reservas asociadas.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see ApartamentoService
 * @see Apartamento
 * @see Reserva
 */
@Service
public class ApartamentoServiceImpl implements ApartamentoService {

    @Autowired
    private ApartamentoRepository apartamentoRepository;

    /**
     * Obtiene todos los apartamentos registrados.
     *
     * @return lista con todos los {@link Apartamento apartamentos}
     */
    @Override
    public List<Apartamento> obtenerTodos() {
        return apartamentoRepository.findAll();
    }

    /**
     * Busca un apartamento a partir de su identificador.
     *
     * @param id identificador del apartamento
     * @return apartamento encontrado o {@code null} si no existe
     */
    @Override
    public Apartamento obtenerPorId(Long id) {
        return apartamentoRepository.findById(id).orElse(null);
    }

    /**
     * Guarda un nuevo apartamento en la base de datos.
     *
     * @param apartamento apartamento que se quiere guardar
     * @return apartamento guardado
     */
    @Override
    public Apartamento guardarApartamento(Apartamento apartamento) {

        validarDatosBasicos(apartamento);
        validarNumeroUnico(apartamento, null);

        return apartamentoRepository.save(apartamento);
    }

    /**
     * Actualiza los datos de un apartamento existente.
     *
     * @param id identificador del apartamento
     * @param apartamento nuevos datos del apartamento
     * @return apartamento actualizado o {@code null} si no existe
     */
    @Override
    public Apartamento actualizarApartamento(Long id, Apartamento apartamento) {
        Apartamento apartamentoActualizado = obtenerPorId(id);

        validarDatosBasicos(apartamento);
        validarNumeroUnico(apartamento, id);

        if (apartamentoActualizado != null) {
            apartamentoActualizado.setNumero(apartamento.getNumero());
            apartamentoActualizado.setCapacidad(apartamento.getCapacidad());
            apartamentoActualizado.setPrecioNoche(apartamento.getPrecioNoche());

            apartamentoRepository.save(apartamentoActualizado);
        }
        return apartamentoActualizado;
    }

    /**
     * Busca un apartamento a partir de su número.
     *
     * @param numero número del apartamento
     * @return apartamento encontrado o {@code null} si no existe
     */
    @Override
    public Apartamento obtenerPorNumero(Integer numero) {
        return apartamentoRepository.findByNumero(numero);
    }

    /**
     * Elimina un apartamento si no tiene {@link Reserva reservas} asociadas.
     *
     * @param id identificador del apartamento
     * @throws IllegalArgumentException si el apartamento tiene reservas
     * asociadas
     */
    @Override
    public void eliminarApartamento(Long id) {
        Apartamento apartamento = obtenerPorId(id);
        if (apartamento.getReservas().isEmpty()) {
            apartamentoRepository.deleteById(id);
        } else {
            throw new IllegalArgumentException(
                    "No se puede eliminar un apartamento con reservas"
            );
        }
    }

    /**
     * Obtiene las reservas asociadas a un apartamento.
     *
     * @param id identificador del apartamento
     * @return lista de {@link Reserva reservas} o {@code null} si el
     * apartamento no existe
     */
    @Override
    public List<Reserva> obtenerReservas(Long id) {
        Apartamento apartamento = obtenerPorId(id);
        List<Reserva> reservas = null;

        if (apartamento != null) {
            reservas = apartamento.getReservas();
        }

        return reservas;
    }

    /**
     * Valida los datos básicos de un apartamento.
     *
     * Comprueba que el número del apartamento esté informado, que la capacidad
     * sea mayor que cero y que el precio por noche tenga un valor válido.
     *
     * @param apartamento apartamento que se desea validar
     * @throws IllegalArgumentException si alguno de los datos es nulo o no
     * cumple las restricciones establecidas
     */
    private void validarDatosBasicos(Apartamento apartamento) {

        if (apartamento.getNumero() == null) {
            throw new IllegalArgumentException("El número del apartamento es obligatorio");
        }
        if (apartamento.getCapacidad() == null || apartamento.getCapacidad() <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que 0");
        }
        if (apartamento.getPrecioNoche() == null || apartamento.getPrecioNoche() <= 0) {
            throw new IllegalArgumentException("El precio por noche debe ser mayor que 0");
        }
    }

    private void validarNumeroUnico(Apartamento apartamento, Long idApartamentoActual) {

        Apartamento apartamentoEncontrado = apartamentoRepository.findByNumero(apartamento.getNumero());

        if (apartamentoEncontrado != null) {
            if (idApartamentoActual == null || !apartamentoEncontrado.getId().equals(idApartamentoActual)) {
                throw new IllegalArgumentException("Ya existe un apartamento con ese número");
            }
        }
    }
}
