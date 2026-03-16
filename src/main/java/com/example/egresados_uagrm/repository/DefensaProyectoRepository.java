package com.example.egresados_uagrm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.egresados_uagrm.entity.DefensaProyecto;

public interface DefensaProyectoRepository extends JpaRepository<DefensaProyecto, Long> {

    // luego puedes agregar filtros, ejemplo:
    // List<DefensaProyecto> findByNombrePostulanteContainingIgnoreCase(String
    // nombre);
    List<DefensaProyecto> findByCreadorId(Long userId);
}
