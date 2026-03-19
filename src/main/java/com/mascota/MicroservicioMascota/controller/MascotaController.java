package com.mascota.MicroservicioMascota.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mascota.MicroservicioMascota.dto.MascotaDTO;
import com.mascota.MicroservicioMascota.service.MascotaService;

@RestController
@RequestMapping("/mascotas")
public class MascotaController {

    @Autowired
    MascotaService mascotaService;

    @GetMapping
    public List<MascotaDTO> getMascotas() {
        return mascotaService.getMascotas();
    }

    @PostMapping
    public MascotaDTO createMascota(@RequestBody MascotaDTO mascotaDTO) {
        return mascotaService.createMascota(mascotaDTO);
    }
}
