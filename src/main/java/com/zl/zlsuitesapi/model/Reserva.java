package com.zl.zlsuitesapi.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Representa una reserva realizada dentro de la aplicación.
 *
 * Cada reserva está asociada a un {@link Cliente}, un {@link Apartamento} y
 * puede incluir varios {@link ServicioExtra servicios extra}.
 *
 * La reserva almacena las fechas de entrada y salida, el número de huéspedes y
 * el precio total de la estancia.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see Cliente
 * @see Apartamento
 * @see ServicioExtra
 */
@Entity
@Table(name = "reservas")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate fechaEntrada;

    @Column(nullable = false)
    private LocalDate fechaSalida;

    @Column(nullable = false)
    private Integer numeroHuespedes;

    @Column(nullable = false)
    private Double precioTotal;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "apartamento_id")
    private Apartamento apartamento;

    @ManyToMany
    @JoinTable(
            name = "extra_reserva",
            joinColumns = @JoinColumn(name = "reserva_id"),
            inverseJoinColumns = @JoinColumn(name = "servicio_id")
    )
    private List<ServicioExtra> servicios = new ArrayList<>();

    public Reserva() {
    }

    /**
     * Crea una nueva reserva con todos sus datos.
     *
     * @param fechaEntrada fecha de entrada de la reserva
     * @param fechaSalida fecha de salida de la reserva
     * @param numeroHuespedes número de huéspedes
     * @param precioTotal precio total de la reserva
     * @param cliente cliente asociado a la reserva
     * @param apartamento apartamento reservado
     * @param servicios servicios extra asociados
     */
    public Reserva(LocalDate fechaEntrada, LocalDate fechaSalida, Integer numeroHuespedes, Double precioTotal,
            Cliente cliente, Apartamento apartamento) {
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numeroHuespedes = numeroHuespedes;
        this.precioTotal = precioTotal;
        this.cliente = cliente;
        this.apartamento = apartamento;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public Integer getNumeroHuespedes() {
        return numeroHuespedes;
    }

    public void setNumeroHuespedes(Integer numeroHuespedes) {
        this.numeroHuespedes = numeroHuespedes;
    }

    public Double getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(Double precioTotal) {
        this.precioTotal = precioTotal;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Apartamento getApartamento() {
        return apartamento;
    }

    public void setApartamento(Apartamento apartamento) {
        this.apartamento = apartamento;
    }

    public List<ServicioExtra> getServicios() {
        return servicios;
    }

    public void setServicios(List<ServicioExtra> servicios) {
        this.servicios = servicios;
    }

    @Override
    public String toString() {
        return "Reserva{"
                + "id=" + id
                + ", fechaEntrada=" + fechaEntrada
                + ", fechaSalida=" + fechaSalida
                + ", numeroHuespedes=" + numeroHuespedes
                + ", precioTotal=" + precioTotal
                + ", cliente=" + cliente.getNombre()
                + ", apartamento=" + apartamento.getNumero()
                + "}";
    }

}
