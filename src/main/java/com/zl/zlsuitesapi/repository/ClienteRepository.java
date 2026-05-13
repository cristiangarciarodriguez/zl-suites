package com.zl.zlsuitesapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zl.zlsuitesapi.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
