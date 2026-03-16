package com.example.egresados_uagrm.service;
// src/main/java/com/example/egresados_uagrm/service/EstadoDefensaProyectoService.java

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.egresados_uagrm.entity.EstadoDefensaProyecto;
import com.example.egresados_uagrm.repository.EstadoDefensaProyectoRepository;

@Service
public class EstadoDefensaProyectoService {

    private final EstadoDefensaProyectoRepository repo;

    public EstadoDefensaProyectoService(EstadoDefensaProyectoRepository repo) {
        this.repo = repo;
    }

    public List<EstadoDefensaProyecto> listarTodos() {
        // ordenados por nombre, opcional
        return repo.findAll(Sort.by("nombre").ascending());
    }

    public EstadoDefensaProyecto obtenerPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Estado de defensa no encontrado con id " + id));
    }

    public EstadoDefensaProyecto crear(EstadoDefensaProyecto estado) {
        // aquí podrías validar que no exista otro con el mismo nombre
        return repo.save(estado);
    }

    public EstadoDefensaProyecto actualizar(Long id, EstadoDefensaProyecto cambios) {
        EstadoDefensaProyecto existente = obtenerPorId(id);

        existente.setNombre(cambios.getNombre());
        existente.setDescripcion(cambios.getDescripcion());

        return repo.save(existente);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
