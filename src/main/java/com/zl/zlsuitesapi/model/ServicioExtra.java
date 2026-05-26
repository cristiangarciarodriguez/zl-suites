package com.zl.zlsuitesapi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Representa un servicio extra que puede añadirse a una {@link Reserva}.
 *
 * Cada servicio dispone de un nombre y un precio adicional que se suma al coste
 * total de la reserva.
 *
 * @author Cristian
 * @since 1.0
 * @version 1.0
 * @see Reserva
 */
@Entity
@Table(name = "servicios")
public class ServicioExtra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private Double precio;

    public ServicioExtra() {
    }

    /**
     * Crea un nuevo servicio extra con sus datos básicos.
     *
     * @param nombre nombre del servicio
     * @param precio precio adicional del servicio
     */
    public ServicioExtra(String nombre, Double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "ServicioExtra{"
                + "id=" + id
                + ", nombre=" + nombre
                + ", precio=" + precio
                + "}";
    }
}
