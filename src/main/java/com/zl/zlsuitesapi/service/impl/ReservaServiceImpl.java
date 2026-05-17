package com.zl.zlsuitesapi.service.impl;

import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.model.ServicioExtra;
import com.zl.zlsuitesapi.repository.ReservaRepository;
import com.zl.zlsuitesapi.service.ReservaService;

@Service

public class ReservaServiceImpl implements ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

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

            //Valído la nueva reserva con los nuevos datos
            validarReserva(reservaActualizada, id);

            //Vuelvo a calcular el precio de la reserva por si ha cambiado
            //el apartamento, los dias o los servicos extras
            reservaActualizada.setPrecioTotal(calcularPrecioTotal(reservaActualizada));

            //Guardo la reservaActualizada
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
}
