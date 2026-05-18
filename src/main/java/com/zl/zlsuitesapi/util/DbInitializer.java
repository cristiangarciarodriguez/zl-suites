package com.zl.zlsuitesapi.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DbInitializer implements CommandLineRunner {

    @Autowired
    private ClienteInitializer clienteInitializer;

    @Autowired
    private ApartamentoInitializer apartamentoInitializer;

    @Autowired
    private ServicioExtraInitializer servicioExtraInitializer;

    @Autowired
    private ReservaInitializer reservaInitializer;

    @Override
    public void run(String... args) {

        clienteInitializer.generarClientes();
        apartamentoInitializer.generarApartamentos();
        servicioExtraInitializer.generarServicios();
        reservaInitializer.generarReservas();

    }
}
