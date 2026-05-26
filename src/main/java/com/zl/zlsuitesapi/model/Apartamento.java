package com.zl.zlsuitesapi.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 * Representa un apartamento disponible dentro de la aplicación.
 *
 * Cada apartamento tiene un número identificador, una capacidad máxima de
 * huéspedes y un precio por noche.
 *
 * Un apartamento puede tener múltiples {@link Reserva reservas} asociadas.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see Reserva
 */
@Entity
@Table(name = "apartamentos")
public class Apartamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Integer numero;

    @Column(nullable = false)
    private Integer capacidad;

    @Column(nullable = false)
    private Double precioNoche;

    @JsonIgnore
    @OneToMany(mappedBy = "apartamento")
    private List<Reserva> reservas = new ArrayList<>();

    public Apartamento() {
    }

    /**
     * Crea un nuevo apartamento con sus datos básicos.
     *
     * @param numero número identificador del apartamento
     * @param capacidad capacidad máxima de huéspedes
     * @param precioNoche precio por noche del apartamento
     */
    public Apartamento(Integer numero, Integer capacidad, Double precioNoche) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.precioNoche = precioNoche;
    }

    public Long getId() {
        return id;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public Double getPrecioNoche() {
        return precioNoche;
    }

    public void setPrecioNoche(Double precioNoche) {
        this.precioNoche = precioNoche;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(List<Reserva> reservas) {
        this.reservas = reservas;
    }

    @Override
    public String toString() {
        return "Apartamento{"
                + "id=" + id
                + ", numero=" + numero
                + ", capacidad=" + capacidad
                + ", precioNoche=" + precioNoche
                + "}";
    }

}
