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

    @Override
    public List<Reserva> obtenerTodas() {
        return reservaRepository.findAll();

    }

    @Override
    public Reserva obtenerPorId(Long id) {
        return reservaRepository.findById(id).orElse(null);
    }

    @Override
    public Reserva guardarReserva(Reserva reserva) {

        cargarDatosCompletosReserva(reserva);
        validarReserva(reserva, null);
        reserva.setPrecioTotal(calcularPrecioTotal(reserva));
        reserva = reservaRepository.save(reserva);

        return reserva;
    }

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

            cargarDatosCompletosReserva(reservaActualizada);

            //Valído la nueva reserva con los nuevos datos
            validarReserva(reservaActualizada, id);
            reservaActualizada.setPrecioTotal(calcularPrecioTotal(reservaActualizada));

            reservaRepository.save(reservaActualizada);
        }

        return reservaActualizada;
    }

    @Override
    public void eliminarReserva(Long id) {
        reservaRepository.deleteById(id);
    }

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

    @Override
    public long calcularNumeroNoches(Reserva reserva) {
        return ChronoUnit.DAYS.between(reserva.getFechaEntrada(), reserva.getFechaSalida());
    }

    @Override
    public void validarReserva(Reserva reserva, Long idReservaActual) {
        //Compruebo que la fecha de entrada no se anterior al momento en el que se hace la reserva
        if (reserva.getFechaEntrada().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de entrada no puede ser anterior a hoy");
        }

        // Compruebo que el número de huespedes no sea menos que 1
        if (reserva.getNumeroHuespedes() == null || reserva.getNumeroHuespedes() <= 0) {
            throw new IllegalArgumentException("El númeor de huespedes es obligatorio");
        }

        //Compruebo disponibilidad
        if (!comprobarDisponibilidad(reserva, idReservaActual)) {
            throw new IllegalArgumentException("Apartamento ocupado en esas fechas");
        }

        // Compruebo capacidad
        if (reserva.getApartamento().getCapacidad() < reserva.getNumeroHuespedes()) {
            throw new IllegalArgumentException("El número de huéspedes supera la capacidad del apartamento");
        }

        //Compruebo fechas
        if (!reserva.getFechaSalida().isAfter(reserva.getFechaEntrada())) {
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la fecha de entrada");
        }
    }

    @Override
    public List<Reserva> obtenerReservasPorCliente(Long clienteId) {
        return reservaRepository.findByClienteId(clienteId);
    }

    @Override
    public List<Reserva> obtenerReservasPorApartamento(Integer numeroApartamento) {
        return reservaRepository.findByApartamentoNumero(numeroApartamento);
    }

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
}
