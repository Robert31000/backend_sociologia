package com.example.egresados_uagrm.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.egresados_uagrm.entity.EstadoDefensaProyecto;

public interface EstadoDefensaProyectoRepository
        extends JpaRepository<EstadoDefensaProyecto, Long> {

    Optional<EstadoDefensaProyecto> findByNombre(String nombre);
}
