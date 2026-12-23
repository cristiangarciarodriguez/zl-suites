package com.zl.zlsuitesapi.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.zl.zlsuitesapi.model.Apartamento;
import com.zl.zlsuitesapi.model.Cliente;
import com.zl.zlsuitesapi.model.Reserva;
import com.zl.zlsuitesapi.service.ApartamentoService;
import com.zl.zlsuitesapi.service.ClienteService;
import com.zl.zlsuitesapi.service.ReservaService;

import jakarta.transaction.Transactional;

@SpringBootTest
@Transactional
public class ReservaServiceImplTest {

    @Autowired
    private ReservaService reservaService;

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private ApartamentoService apartamentoService;

    private Reserva reserva;
    private Cliente cliente;
    private Apartamento apartamento;

    @BeforeEach
    void inicializar() {

        cliente = new Cliente("Cristian", "prueba-alta@example.invalid", "TEST-001");
        cliente = clienteService.guardarCliente(cliente);

        apartamento = new Apartamento(101, 4, 100.0);
        apartamento = apartamentoService.guardarApartamento(apartamento);

        reserva = new Reserva();
        reserva.setCliente(cliente);
        reserva.setApartamento(apartamento);
        reserva.setFechaEntrada(LocalDate.now().plusDays(2));
        reserva.setFechaSalida(LocalDate.now().plusDays(5));
        reserva.setNumeroHuespedes(2);
        reserva.setServicios(new ArrayList<>());
    }

    @Test
    @DisplayName("Obtener todas devuelve una lista no nula")
    void obtenerTodasDevuelveListaNoNula() {
        List<Reserva> reservas = reservaService.obtenerTodas();

        assertNotNull(reservas);
    }

    @Test
    @DisplayName("Obtener por id devuelve la reserva cuando existe")
    void obtenerPorIdDevuelveReservaCuandoExiste() {

        Reserva guardada = reservaService.guardarReserva(reserva);
        Reserva encontrada = reservaService.obtenerPorId(guardada.getId());

        assertNotNull(encontrada);
        assertEquals(guardada.getId(), encontrada.getId());
        assertEquals(cliente.getId(), encontrada.getCliente().getId());
    }

    @Test
    @DisplayName("Obtener por id devuelve null cuando la reserva no existe")
    void obtenerPorIdDevuelveNullCuandoReservaNoExiste() {

        Reserva encontrada = reservaService.obtenerPorId(888888L);

        assertNull(encontrada);
    }

    @Test
    @DisplayName("Guardar reserva guarda correctamente los datos")
    void guardarReservaGuardaCorrectamente() {

        Reserva guardada = reservaService.guardarReserva(reserva);

        assertNotNull(guardada);
        assertNotNull(guardada.getId());
        assertEquals(cliente.getId(), guardada.getCliente().getId());
        assertEquals(apartamento.getId(), guardada.getApartamento().getId());
        assertEquals(2, guardada.getNumeroHuespedes());
    }

    @Test
    @DisplayName("Actualizar reserva modifica correctamente los datos")
    void actualizarReservaModificaCorrectamenteLosDatos() {

        Reserva guardada = reservaService.guardarReserva(reserva);
        Reserva nuevosDatos = new Reserva();

        nuevosDatos.setCliente(cliente);
        nuevosDatos.setApartamento(apartamento);
        nuevosDatos.setFechaEntrada(LocalDate.now().plusDays(10));
        nuevosDatos.setFechaSalida(LocalDate.now().plusDays(15));
        nuevosDatos.setNumeroHuespedes(3);
        nuevosDatos.setServicios(new ArrayList<>());
        Reserva actualizada = reservaService.actualizarReserva(guardada.getId(), nuevosDatos);

        assertNotNull(actualizada);
        assertEquals(3, actualizada.getNumeroHuespedes());
        assertEquals(LocalDate.now().plusDays(10), actualizada.getFechaEntrada());
    }

    @Test
    @DisplayName("Eliminar reserva elimina correctamente la reserva")
    void eliminarReservaEliminaCorrectamente() {

        Reserva guardada = reservaService.guardarReserva(reserva);
        reservaService.eliminarReserva(guardada.getId());
        Reserva encontrada = reservaService.obtenerPorId(guardada.getId());

        assertNull(encontrada);
    }

    @Test
    @DisplayName("Calcular precio total calcula correctamente el precio sin servicios")
    void calcularPrecioTotalCalculaCorrectamenteSinServicios() {

        double precioTotal = reservaService.calcularPrecioTotal(reserva);

        assertEquals(300.0, precioTotal);
    }

    @Test
    @DisplayName("Comprobar disponibilidad devuelve false si las fechas se solapan")
    void comprobarDisponibilidadDevuelveFalseSiFechasSeSolapan() {

        Reserva guardada = reservaService.guardarReserva(reserva);
        Apartamento apartamentoConReservas = apartamentoService.obtenerPorId(apartamento.getId());
        apartamentoConReservas.getReservas().add(guardada);
        Reserva reservaSolapada = new Reserva();

        reservaSolapada.setCliente(cliente);
        reservaSolapada.setApartamento(apartamentoConReservas);
        reservaSolapada.setFechaEntrada(LocalDate.now().plusDays(3));
        reservaSolapada.setFechaSalida(LocalDate.now().plusDays(6));
        reservaSolapada.setNumeroHuespedes(2);
        reservaSolapada.setServicios(new ArrayList<>());

        boolean disponible = reservaService.comprobarDisponibilidad(reservaSolapada, null);
        assertFalse(disponible);
    }

    @Test
    @DisplayName("Comprobar disponibilidad devuelve true si las fechas no se solapan")
    void comprobarDisponibilidadDevuelveTrueSiFechasNoSeSolapan() {

        reservaService.guardarReserva(reserva);
        Reserva reservaNoSolapada = new Reserva();

        reservaNoSolapada.setCliente(cliente);
        reservaNoSolapada.setApartamento(apartamento);
        reservaNoSolapada.setFechaEntrada(LocalDate.now().plusDays(10));
        reservaNoSolapada.setFechaSalida(LocalDate.now().plusDays(15));
        reservaNoSolapada.setNumeroHuespedes(2);
        reservaNoSolapada.setServicios(new ArrayList<>());

        boolean disponible = reservaService.comprobarDisponibilidad(reservaNoSolapada, null);

        assertTrue(disponible);
    }

    @Test
    @DisplayName("Calcular número de noches devuelve la diferencia entre fecha de entrada y salida")
    void calcularNumeroNochesDevuelveDiferenciaEntreFechas() {

        long noches = reservaService.calcularNumeroNoches(reserva);

        assertEquals(3, noches);
    }

    @Test
    @DisplayName("Obtener reservas por cliente devuelve las reservas del cliente")
    void obtenerReservasPorClienteDevuelveReservasDelCliente() {

        reservaService.guardarReserva(reserva);
        List<Reserva> reservas = reservaService.obtenerReservasPorCliente(cliente.getId());

        assertNotNull(reservas);
        assertFalse(reservas.isEmpty());
        assertEquals(cliente.getId(), reservas.get(0).getCliente().getId());
    }

    @Test
    @DisplayName("Obtener reservas por apartamento devuelve las reservas del apartamento")
    void obtenerReservasPorApartamentoDevuelveReservasDelApartamento() {

        reservaService.guardarReserva(reserva);
        List<Reserva> reservas = reservaService.obtenerReservasPorApartamento(apartamento.getNumero());

        assertNotNull(reservas);
        assertFalse(reservas.isEmpty());
        assertEquals(apartamento.getNumero(), reservas.get(0).getApartamento().getNumero());
    }
}
