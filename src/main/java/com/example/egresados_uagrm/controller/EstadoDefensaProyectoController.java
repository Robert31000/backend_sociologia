package com.example.egresados_uagrm.controller;
// src/main/java/com/example/egresados_uagrm/controller/EstadoDefensaProyectoController.java

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.egresados_uagrm.entity.EstadoDefensaProyecto;
import com.example.egresados_uagrm.service.EstadoDefensaProyectoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/estados-defensa-proyecto")
@PreAuthorize("hasRole('ADMIN')")
public class EstadoDefensaProyectoController {

    private final EstadoDefensaProyectoService service;

    public EstadoDefensaProyectoController(EstadoDefensaProyectoService service) {
        this.service = service;
    }

    // LISTAR TODOS (lo que necesitas para el combo del modal)
    @GetMapping
    public ResponseEntity<List<EstadoDefensaProyecto>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    // OPCIONAL: obtener por id
    @GetMapping("/{id}")
    public ResponseEntity<EstadoDefensaProyecto> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    // OPCIONAL: crear
    @PostMapping
    public ResponseEntity<EstadoDefensaProyecto> crear(
            @Valid @RequestBody EstadoDefensaProyecto estado) {
        EstadoDefensaProyecto creado = service.crear(estado);
        return ResponseEntity.ok(creado);
    }

    // OPCIONAL: actualizar
    @PutMapping("/{id}")
    public ResponseEntity<EstadoDefensaProyecto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody EstadoDefensaProyecto estado) {
        EstadoDefensaProyecto actualizado = service.actualizar(id, estado);
        return ResponseEntity.ok(actualizado);
    }

    // OPCIONAL: eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
