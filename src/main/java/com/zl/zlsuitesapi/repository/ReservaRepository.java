package com.zl.zlsuitesapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zl.zlsuitesapi.model.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    List<Reserva> findByClienteId(Long clienteId);

    List<Reserva> findByApartamentoNumero(Integer numero);
}
