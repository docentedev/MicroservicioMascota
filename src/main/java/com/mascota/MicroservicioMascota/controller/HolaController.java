package com.mascota.MicroservicioMascota.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mascota.MicroservicioMascota.service.HolaService;

@RestController
@RequestMapping("/hola")
public class HolaController {

    @Autowired
    HolaService holaService;

    @GetMapping()
    public String getHola() {
        return holaService.getHola();
    }

    @GetMapping("/otra") // Ruta adicional para GET
    public String getHolaOtra() {
        return holaService.getHolaOtra();
    }

    @PostMapping
    public String postHola() {
        return holaService.postHola();
    }
}
