package com.zl.zlsuitesapi.util;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.zl.zlsuitesapi.model.Cliente;
import com.zl.zlsuitesapi.repository.ClienteRepository;

import net.datafaker.Faker;

@Component
public class ClienteInitializer {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private Faker faker;

    public void generarClientes() {

        Cliente cliente;

        for (int i = 0; i < 10; i++) {

            cliente = new Cliente();

            cliente.setNombre(faker.name().fullName());
            cliente.setEmail("cliente" + i + "@example.invalid");
            cliente.setTelefono("DEMO-00" + i);

            clienteRepository.save(cliente);
        }
    }
}
