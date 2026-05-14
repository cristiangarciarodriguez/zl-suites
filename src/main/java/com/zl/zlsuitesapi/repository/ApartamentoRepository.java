package com.zl.zlsuitesapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zl.zlsuitesapi.model.Apartamento;

public interface ApartamentoRepository extends JpaRepository<Apartamento, Long> {

    Apartamento findByNumero(Integer numero);
}
