package com.example.egresados_uagrm.service;
// src/main/java/com/example/egresados_uagrm/service/ModalidadTitulacionService.java

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.DTO.ModalidadTitulacionRequest;
import com.example.egresados_uagrm.entity.ModalidadTitulacion;
import com.example.egresados_uagrm.repository.ModalidadTitulacionRepository;

import lombok.Getter;
import lombok.Setter;

@Service
@Getter
@Setter
public class ModalidadTitulacionService {

    private final ModalidadTitulacionRepository modalidadRepo;

    public ModalidadTitulacionService(ModalidadTitulacionRepository modalidadRepo) {
        this.modalidadRepo = modalidadRepo;
    }

    public List<ModalidadTitulacion> listarTodas() {
        return modalidadRepo.findAll();
    }

    public List<ModalidadTitulacion> listarActivas() {
        return modalidadRepo.findByActivoTrue();
    }

    public ModalidadTitulacion obtenerPorId(Long id) {
        return modalidadRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Modalidad de titulación no encontrada con id " + id));
    }

    public ModalidadTitulacion crear(ModalidadTitulacionRequest req) {
        ModalidadTitulacion m = new ModalidadTitulacion();
        m.setCodigo(req.codigo());
        m.setNombre(req.nombre());
        m.setDescripcion(req.descripcion());
        m.setActivo(req.activo() == null ? true : req.activo());
        return modalidadRepo.save(m);
    }

    public ModalidadTitulacion actualizar(Long id, ModalidadTitulacionRequest req) {
        ModalidadTitulacion m = obtenerPorId(id);

        m.setCodigo(req.codigo());
        m.setNombre(req.nombre());
        m.setDescripcion(req.descripcion());
        if (req.activo() != null) {
            m.setActivo(req.activo());
        }

        return modalidadRepo.save(m);
    }

    // “Eliminar” lógico (desactivar)
    public void desactivar(Long id) {
        ModalidadTitulacion m = obtenerPorId(id);
        m.setActivo(false);
        modalidadRepo.save(m);
    }
}
