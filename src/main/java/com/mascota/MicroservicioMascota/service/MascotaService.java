package com.mascota.MicroservicioMascota.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mascota.MicroservicioMascota.dto.MascotaDTO;
import com.mascota.MicroservicioMascota.model.Mascota;
import com.mascota.MicroservicioMascota.repository.MascotaRepository;

@Service
public class MascotaService {

    @Autowired
    MascotaRepository mascotaRepository;

    public List<MascotaDTO> getMascotas() {
        List<Mascota> mascotas = mascotaRepository.findAll();
        return entityToDTO(mascotas);
    }

    public MascotaDTO createMascota(MascotaDTO mascotaDTO) {
        Mascota mascota = new Mascota();
        mascota.setNombre(mascotaDTO.getNombre());
        mascota.setTipo(mascotaDTO.getTipo());
        mascota.setEdad(mascotaDTO.getEdad());
        Mascota nuevaMascota = mascotaRepository.save(mascota);
        mascotaDTO.setId(nuevaMascota.getId());
        return mascotaDTO;
    }

    private List<MascotaDTO> entityToDTO(List<Mascota> mascotas) {
        List<MascotaDTO> mascotasDTO = new ArrayList<>();
        for (Mascota mascota : mascotas) {
            MascotaDTO mascotaDTO = new MascotaDTO();
            mascotaDTO.setId(mascota.getId());
            mascotaDTO.setNombre(mascota.getNombre());
            mascotaDTO.setTipo(mascota.getTipo());
            mascotaDTO.setEdad(mascota.getEdad());
            mascotasDTO.add(mascotaDTO);
        }
        return mascotasDTO;
    }
}
