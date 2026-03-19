package com.mascota.MicroservicioMascota.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mascota.MicroservicioMascota.model.Mascota;

@Repository
public interface MascotaRepository extends JpaRepository<Mascota, Long> {

}
