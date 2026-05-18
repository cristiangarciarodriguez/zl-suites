package com.zl.zlsuitesapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zl.zlsuitesapi.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Cliente findByTelefono(String telefono);

    Cliente findByEmail(String email);
}
