package com.zl.zlsuitesapi.util;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.zl.zlsuitesapi.model.Apartamento;
import com.zl.zlsuitesapi.model.Cliente;
import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.model.ServicioExtra;
import com.zl.zlsuitesapi.repository.ApartamentoRepository;
import com.zl.zlsuitesapi.repository.ClienteRepository;
import com.zl.zlsuitesapi.repository.ReservaRepository;
import com.zl.zlsuitesapi.repository.ServicioExtraRepository;

@Component
public class ReservaInitializer {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ApartamentoRepository apartamentoRepository;

    @Autowired
    private ServicioExtraRepository servicioExtraRepository;

    @Autowired
    private ReservaRepository reservaRepository;

    public void generarReservas() {

        List<Cliente> clientes = clienteRepository.findAll();
        List<Apartamento> apartamentos = apartamentoRepository.findAll();
        List<ServicioExtra> servicios = servicioExtraRepository.findAll();

        Reserva reserva;
        Cliente cliente;
        Apartamento apartamento;
        List<ServicioExtra> serviciosReserva;

        LocalDate fechaEntrada;
        LocalDate fechaSalida;

        int diasEstancia;
        int numeroServicios;
        int indiceServicio;
        int numeroHuespedes;

        long noches;
        double precioTotal;

        for (int i = 0; i < 15; i++) {

            reserva = new Reserva();

            cliente = clientes.get(i % clientes.size());
            apartamento = apartamentos.get(i % apartamentos.size());

            diasEstancia = 2 + (i % 6); // entre 2 y 7 noches

            fechaEntrada = LocalDate.of(2026, 7, 1).plusDays(i * 8);
            fechaSalida = fechaEntrada.plusDays(diasEstancia);

            numeroHuespedes = 1 + (i % apartamento.getCapacidad());

            serviciosReserva = new ArrayList<>();

            numeroServicios = i % 4; // 0, 1, 2 o 3 servicios

            for (int j = 0; j < numeroServicios; j++) {

                indiceServicio = (i + j) % servicios.size();

                if (!serviciosReserva.contains(servicios.get(indiceServicio))) {
                    serviciosReserva.add(servicios.get(indiceServicio));
                }
            }

            reserva.setCliente(cliente);
            reserva.setApartamento(apartamento);
            reserva.setFechaEntrada(fechaEntrada);
            reserva.setFechaSalida(fechaSalida);
            reserva.setNumeroHuespedes(numeroHuespedes);
            reserva.setServicios(serviciosReserva);

            noches = ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);

            precioTotal = apartamento.getPrecioNoche() * noches;

            for (ServicioExtra servicioExtra : serviciosReserva) {
                precioTotal += servicioExtra.getPrecio() * noches;
            }

            reserva.setPrecioTotal(precioTotal);

            reservaRepository.save(reserva);
        }
    }
}
