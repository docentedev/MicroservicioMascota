package com.mascota.MicroservicioMascota.dto;

import lombok.Data;

@Data
public class MascotaDTO {
    Long id;
    String nombre;
    String tipo;
    Integer edad;
}
