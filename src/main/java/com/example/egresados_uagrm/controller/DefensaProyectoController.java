// src/main/java/com/example/egresados_uagrm/controller/DefensaProyectoController.java
package com.example.egresados_uagrm.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.DefensaProyectoRequest;
import com.example.egresados_uagrm.entity.DefensaProyecto;
import com.example.egresados_uagrm.service.DefensaProyectoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/defensas-proyecto")
public class DefensaProyectoController {

    private final DefensaProyectoService defensaService;

    public DefensaProyectoController(DefensaProyectoService defensaService) {
        this.defensaService = defensaService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<DefensaProyecto> crear(
            @Valid @RequestBody DefensaProyectoRequest request) {

        DefensaProyecto creada = defensaService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    // READ - LISTA
    @GetMapping
    public ResponseEntity<List<DefensaProyecto>> listarTodas() {
        List<DefensaProyecto> lista = defensaService.listarTodas();
        return ResponseEntity.ok(lista);
    }

    // READ - POR ID
    @GetMapping("/{id}")
    public ResponseEntity<DefensaProyecto> obtenerPorId(@PathVariable Long id) {
        DefensaProyecto defensa = defensaService.obtenerPorId(id);
        return ResponseEntity.ok(defensa);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<DefensaProyecto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody DefensaProyectoRequest request) {

        DefensaProyecto actualizada = defensaService.actualizar(id, request);
        return ResponseEntity.ok(actualizada);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        defensaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
