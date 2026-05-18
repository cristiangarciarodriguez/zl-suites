package com.zl.zlsuitesapi.util;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.zl.zlsuitesapi.model.Apartamento;
import com.zl.zlsuitesapi.repository.ApartamentoRepository;

@Component
public class ApartamentoInitializer {

    @Autowired
    private ApartamentoRepository apartamentoRepository;

    public void generarApartamentos() {

        Apartamento apartamento;

        for (int i = 1; i <= 5; i++) {

            apartamento = new Apartamento();

            apartamento.setNumero(i);
            apartamento.setCapacidad(2 + i);
            apartamento.setPrecioNoche(80.0 + (i * 20));

            apartamentoRepository.save(apartamento);
        }
    }
}
