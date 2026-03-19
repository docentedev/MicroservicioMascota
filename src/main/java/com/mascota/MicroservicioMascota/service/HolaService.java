package com.mascota.MicroservicioMascota.service;

import org.springframework.stereotype.Service;

@Service
public class HolaService {
    public String getHola() {
        return "Hola desde el controlador";
    }

    public String getHolaOtra() {
        return "Hola desde el controlador - otra ruta";
    }

    public String postHola() {
        return "Hola desde el controlador con POST";
    }
}
