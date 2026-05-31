package com.zl.zlsuitesapi.service.impl;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zl.zlsuitesapi.model.Apartamento;
import com.zl.zlsuitesapi.model.Cliente;
import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.model.ServicioExtra;
import com.zl.zlsuitesapi.repository.ApartamentoRepository;
import com.zl.zlsuitesapi.repository.ClienteRepository;
import com.zl.zlsuitesapi.repository.ReservaRepository;
import com.zl.zlsuitesapi.repository.ServicioExtraRepository;
import com.zl.zlsuitesapi.service.ReservaService;

/**
 * Implementación del servicio de {@link Reserva}.
 *
 * Esta clase contiene la lógica necesaria para gestionar las reservas de la
 * aplicación.
 *
 * Desde aquí se controlan operaciones como la disponibilidad de apartamentos,
 * el cálculo del precio total y las validaciones de las reservas.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see ReservaService
 * @see Reserva
 * @see Cliente
 * @see Apartamento
 * @see ServicioExtra
 */
@Service
public class ReservaServiceImpl implements ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private ApartamentoRepository apartamentoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ServicioExtraRepository servicioExtraRepository;

    /**
     * Obtiene todas las reservas registradas.
     *
     * @return lista con todas las {@link Reserva reservas}
     */
    @Override
    public List<Reserva> obtenerTodas() {
        return reservaRepository.findAll();
    }

    /**
     * Busca una reserva a partir de su identificador.
     *
     * @param id identificador de la reserva
     * @return reserva encontrada o {@code null} si no existe
     */
    @Override
    public Reserva obtenerPorId(Long id) {
        return reservaRepository.findById(id).orElse(null);
    }

    /**
     * Guarda una nueva reserva en la base de datos.
     *
     * Antes de guardarla se validan los datos, se comprueba la disponibilidad
     * del apartamento y se calcula el precio total.
     *
     * @param reserva reserva que se quiere guardar
     * @return reserva guardada
     */
    @Override
    public Reserva guardarReserva(Reserva reserva) {

        validarDatosBasicosReserva(reserva);
        cargarDatosCompletosReserva(reserva);
        validarReserva(reserva, null);
        reserva.setPrecioTotal(calcularPrecioTotal(reserva));
        reserva = reservaRepository.save(reserva);
        return reserva;
    }

    /**
     * Actualiza los datos de una reserva existente.
     *
     * Antes de actualizarla se vuelven a comprobar las validaciones y la
     * disponibilidad.
     *
     * @param id identificador de la reserva
     * @param reserva nuevos datos de la reserva
     * @return reserva actualizada o {@code null} si no existe
     */
    @Override
    public Reserva actualizarReserva(Long id, Reserva reserva) {
        Reserva reservaActualizada = obtenerPorId(id);

        if (reservaActualizada != null) {
            // Actualizo datos
            reservaActualizada.setApartamento(reserva.getApartamento());
            reservaActualizada.setCliente(reserva.getCliente());
            reservaActualizada.setFechaEntrada(reserva.getFechaEntrada());
            reservaActualizada.setFechaSalida(reserva.getFechaSalida());
            reservaActualizada.setNumeroHuespedes(reserva.getNumeroHuespedes());
            reservaActualizada.setServicios(reserva.getServicios());

            validarDatosBasicosReserva(reserva);
            cargarDatosCompletosReserva(reservaActualizada);

            //Valido la nueva reserva con los nuevos datos
            validarReserva(reservaActualizada, id);
            reservaActualizada.setPrecioTotal(calcularPrecioTotal(reservaActualizada));
            reservaRepository.save(reservaActualizada);
        }
        return reservaActualizada;
    }

    /**
     * Elimina una reserva de la aplicación.
     *
     * @param id identificador de la reserva
     */
    @Override
    public void eliminarReserva(Long id) {
        reservaRepository.deleteById(id);
    }

    /**
     * Calcula el precio total de una reserva.
     *
     * El cálculo tiene en cuenta el precio por noche del apartamento y los
     * servicios extra añadidos.
     *
     * @param reserva reserva que se quiere calcular
     * @return precio total de la reserva
     */
    @Override
    public double calcularPrecioTotal(Reserva reserva) {
        List<ServicioExtra> serviciosContratados = reserva.getServicios();
        long noches = calcularNumeroNoches(reserva);
        double precioTotal = reserva.getApartamento().getPrecioNoche() * noches;

        for (ServicioExtra servicioExtra : serviciosContratados) {
            precioTotal += servicioExtra.getPrecio() * noches;
        }
        return precioTotal;
    }

    /**
     * Comprueba si un apartamento está disponible para las fechas de una
     * reserva.
     *
     * @param reserva reserva que se quiere comprobar
     * @param idReservaActual identificador de la reserva actual cuando se está
     * actualizando
     * @return {@code true} si el apartamento está disponible o {@code false} si
     * ya está ocupado
     */
    @Override
    public boolean comprobarDisponibilidad(Reserva reserva, Long idReservaActual) {

        List<Reserva> reservasApartamento = reserva.getApartamento().getReservas();
        boolean disponible = true;
        boolean esLaMismaReserva;

        for (Reserva res : reservasApartamento) {
            esLaMismaReserva = false;

            if (idReservaActual != null) {
                if (res.getId().equals(idReservaActual)) {
                    esLaMismaReserva = true;
                }
            }

            if (!esLaMismaReserva) {

                if (reserva.getFechaEntrada().isBefore(res.getFechaSalida())
                        && reserva.getFechaSalida().isAfter(res.getFechaEntrada())) {
                    disponible = false;
                }
            }
        }
        return disponible;
    }

    /**
     * Calcula el número de noches de una reserva.
     *
     * @param reserva reserva que se quiere calcular
     * @return número de noches de estancia
     */
    @Override
    public long calcularNumeroNoches(Reserva reserva) {
        return ChronoUnit.DAYS.between(reserva.getFechaEntrada(), reserva.getFechaSalida());
    }

    /**
     * Comprueba que los datos de la reserva sean válidos.
     *
     * Se valida el número de huéspedes, las fechas y la disponibilidad del
     * apartamento.
     *
     * @param reserva reserva que se quiere validar
     * @param idReservaActual identificador de la reserva actual cuando se está
     * actualizando
     */
    @Override
    public void validarReserva(Reserva reserva, Long idReservaActual) {

        // Compruebo que el cliente exista
        if (reserva.getCliente() == null || reserva.getCliente().getId() == null) {
            throw new IllegalArgumentException("El cliente es obligatorio");
        }

        // Compruebo que el apartamento exista
        if (reserva.getApartamento() == null || reserva.getApartamento().getId() == null) {
            throw new IllegalArgumentException("El apartamento es obligatorio");
        }

        // Compruebo que las fechas no estén vacías
        if (reserva.getFechaEntrada() == null || reserva.getFechaSalida() == null) {
            throw new IllegalArgumentException("La fecha de entrada y salida son obligatorias");
        }

        // Compruebo que la fecha de entrada no sea anterior a hoy
        if (reserva.getFechaEntrada().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de entrada no puede ser anterior a hoy");
        }

        // Compruebo que la fecha de salida sea posterior a la entrada
        if (!reserva.getFechaSalida().isAfter(reserva.getFechaEntrada())) {
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la fecha de entrada");
        }

        // Compruebo que el número de huéspedes sea válido
        if (reserva.getNumeroHuespedes() == null || reserva.getNumeroHuespedes() <= 0) {
            throw new IllegalArgumentException("El número de huéspedes es obligatorio");
        }

        // Compruebo disponibilidad
        if (!comprobarDisponibilidad(reserva, idReservaActual)) {
            throw new IllegalArgumentException("Apartamento ocupado en esas fechas");
        }

        // Compruebo disponibilidad de cochera
        validarCocherasDisponibles(reserva, idReservaActual);

        // Compruebo capacidad máxima
        if (reserva.getApartamento().getCapacidad() < reserva.getNumeroHuespedes()) {
            throw new IllegalArgumentException("El número de huéspedes supera la capacidad del apartamento");
        }
    }

    /**
     * Obtiene las reservas asociadas a un cliente.
     *
     * @param clienteId identificador del cliente
     * @return lista de {@link Reserva reservas} del cliente
     */
    @Override
    public List<Reserva> obtenerReservasPorCliente(Long clienteId) {
        return reservaRepository.findByClienteId(clienteId);
    }

    /**
     * Obtiene las reservas asociadas a un apartamento.
     *
     * @param numeroApartamento número del apartamento
     * @return lista de {@link Reserva reservas} del apartamento
     */
    @Override
    public List<Reserva> obtenerReservasPorApartamento(Integer numeroApartamento) {
        return reservaRepository.findByApartamentoNumero(numeroApartamento);
    }

    /**
     * Carga los datos completos relacionados con una reserva.
     *
     * Este método obtiene el {@link Cliente}, el {@link Apartamento} y los
     * {@link ServicioExtra servicios extra} completos desde la base de datos.
     *
     * @param reserva reserva cuyos datos se quieren completar
     */
    private void cargarDatosCompletosReserva(Reserva reserva) {

        Apartamento apartamento = apartamentoRepository.findById(reserva.getApartamento().getId())
                .orElse(null);

        Cliente cliente = clienteRepository.findById(reserva.getCliente().getId())
                .orElse(null);

        List<ServicioExtra> serviciosContratados = new ArrayList<>();
        List<ServicioExtra> serviciosPostman = reserva.getServicios();
        ServicioExtra servicioEncontrado;

        if (apartamento == null || cliente == null) {
            throw new IllegalArgumentException("Cliente o apartamento no encontrado");
        }
        if (serviciosPostman != null) {
            for (ServicioExtra servicioExtra : serviciosPostman) {
                servicioEncontrado = servicioExtraRepository.findById(servicioExtra.getId())
                        .orElse(null);

                if (servicioEncontrado == null) {
                    throw new IllegalArgumentException("Servicio extra no encontrado");
                }
                serviciosContratados.add(servicioEncontrado);
            }
        }
        reserva.setApartamento(apartamento);
        reserva.setCliente(cliente);
        reserva.setServicios(serviciosContratados);
    }

    /**
     * Comprueba si existen plazas de garaje disponibles para las fechas de una
     * reserva.
     *
     * Si la reserva solicita el servicio extra "Plaza de garaje", se buscan
     * todas las reservas que se solapan en fechas con la reserva actual y se
     * contabilizan las plazas de garaje ya ocupadas. En caso de que se alcance
     * el número máximo permitido de plazas, se lanza una excepción.
     *
     * Durante una actualización se excluye la propia reserva para evitar
     * contabilizarla como ocupada.
     *
     * @param reserva reserva que se desea validar
     * @param idReservaActual identificador de la reserva actual cuando se está
     * actualizando. Será {@code null} en operaciones de creación.
     * @throws IllegalArgumentException si no hay plazas de garaje disponibles
     * para las fechas indicadas
     */
    private void validarCocherasDisponibles(Reserva reserva, Long idReservaActual) {
        List<Reserva> reservas;
        List<Reserva> reservasSolapadas = new ArrayList<>();
        int cocherasOcupadas = 0;
        boolean solicitaCochera = false;
        boolean esLaMismaReserva;
        boolean fechaSolapada;
        int maxCocheras = 2;

        List<ServicioExtra> serviciosAContratar = reserva.getServicios();

        // Si la reserva a validar contiene "Plaza de garaje" en los servicios extra solicitados
        // compruebo si hay plazas disponibles.
        for (ServicioExtra servicioExtra : serviciosAContratar) {
            if (servicioExtra.getNombre().equalsIgnoreCase("Plaza de garaje")) {
                solicitaCochera = true;
            }
        }
        if (solicitaCochera) {
            reservas = reservaRepository.findAll();

            // Busco en las reservas obviando la misma (en el caso de Actualizar reserva)
            for (Reserva reservaExistente : reservas) {
                esLaMismaReserva = false;

                if (idReservaActual != null) {
                    if (reservaExistente.getId().equals(idReservaActual)) {
                        esLaMismaReserva = true;
                    }
                }
                fechaSolapada = reserva.getFechaEntrada().isBefore(reservaExistente.getFechaSalida())
                        && reserva.getFechaSalida().isAfter(reservaExistente.getFechaEntrada());

                if (!esLaMismaReserva && fechaSolapada) {
                    reservasSolapadas.add(reservaExistente);
                }
            }

            for (Reserva reservaSolapada : reservasSolapadas) {
                for (ServicioExtra servicioExtra : reservaSolapada.getServicios()) {
                    if (servicioExtra.getNombre().equalsIgnoreCase("Plaza de garaje")) {
                        cocherasOcupadas++;
                    }
                }
            }
            if (cocherasOcupadas >= maxCocheras) {
                throw new IllegalArgumentException("No hay plazas de garaje disponibles para esas fechas");
            }
        }
    }

    /**
     * Valida los datos básicos de una reserva.
     *
     * Comprueba que la reserva tenga un cliente y un apartamento asociados, que
     * las fechas de entrada y salida estén informadas y que el número de
     * huéspedes sea válido.
     *
     * @param reserva reserva que se desea validar
     * @throws IllegalArgumentException si falta algún dato obligatorio o alguno
     * de los valores no es válido
     */
    private void validarDatosBasicosReserva(Reserva reserva) {

        if (reserva.getCliente() == null || reserva.getCliente().getId() == null) {
            throw new IllegalArgumentException("El cliente es obligatorio");
        }

        if (reserva.getApartamento() == null || reserva.getApartamento().getId() == null) {
            throw new IllegalArgumentException("El apartamento es obligatorio");
        }

        if (reserva.getFechaEntrada() == null || reserva.getFechaSalida() == null) {
            throw new IllegalArgumentException("La fecha de entrada y salida son obligatorias");
        }

        if (reserva.getNumeroHuespedes() == null || reserva.getNumeroHuespedes() <= 0) {
            throw new IllegalArgumentException("El número de huéspedes es obligatorio");
        }
    }
}
