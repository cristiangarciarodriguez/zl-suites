package com.zl.zlsuitesapi.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.zl.zlsuitesapi.model.ServicioExtra;
import com.zl.zlsuitesapi.repository.ServicioExtraRepository;

@Component
public class ServicioExtraInitializer {

    @Autowired
    private ServicioExtraRepository servicioExtraRepository;

    public void generarServicios() {

        String[] nombres = {
                "Desayuno",
                "Plaza de garaje",
                "Acceso piscina",
                "Limpieza extra",
                "Late check-out"
        };

        double[] precios = {
                8.0,
                12.0,
                10.0,
                25.0,
                15.0
        };

        ServicioExtra servicio;

        for (int i = 0; i < nombres.length; i++) {

            servicio = new ServicioExtra();

            servicio.setNombre(nombres[i]);
            servicio.setPrecio(precios[i]);

            servicioExtraRepository.save(servicio);
        }
    }
}