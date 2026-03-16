package com.example.egresados_uagrm.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.egresados_uagrm.entity.ModalidadTitulacion;

public interface ModalidadTitulacionRepository
        extends JpaRepository<ModalidadTitulacion, Long> {

    Optional<ModalidadTitulacion> findByCodigo(String codigo);

    List<ModalidadTitulacion> findByActivoTrue();

    public List<ModalidadTitulacion> findAllByActivoTrue();
}
