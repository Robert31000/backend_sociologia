package com.example.egresados_uagrm.controller;
// src/main/java/com/example/egresados_uagrm/controller/ModalidadTitulacionController.java

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.ModalidadTitulacionRequest;
import com.example.egresados_uagrm.entity.ModalidadTitulacion;
import com.example.egresados_uagrm.service.ModalidadTitulacionService;

@RestController
@RequestMapping("/api/modalidades-titulacion")
@CrossOrigin(origins = "*") // ajusta si quieres limitar orígenes
public class ModalidadTitulacionController {

    private final ModalidadTitulacionService modalidadService;

    public ModalidadTitulacionController(ModalidadTitulacionService modalidadService) {
        this.modalidadService = modalidadService;
    }

    // GET /api/modalidades-titulacion → lista solo activas (para combos)
    @GetMapping
    public ResponseEntity<List<ModalidadTitulacion>> listarActivas() {
        return ResponseEntity.ok(modalidadService.listarActivas());
    }

    // GET /api/modalidades-titulacion/todas → lista todas
    @GetMapping("/todas")
    public ResponseEntity<List<ModalidadTitulacion>> listarTodas() {
        return ResponseEntity.ok(modalidadService.listarTodas());
    }

    // GET /api/modalidades-titulacion/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ModalidadTitulacion> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(modalidadService.obtenerPorId(id));
    }

    // POST /api/modalidades-titulacion → crear nueva modalidad
    @PostMapping
    public ResponseEntity<ModalidadTitulacion> crear(
            @RequestBody ModalidadTitulacionRequest request) {
        ModalidadTitulacion creada = modalidadService.crear(request);
        return ResponseEntity.ok(creada);
    }

    // PUT /api/modalidades-titulacion/{id} → actualizar
    @PutMapping("/{id}")
    public ResponseEntity<ModalidadTitulacion> actualizar(
            @PathVariable Long id,
            @RequestBody ModalidadTitulacionRequest request) {
        ModalidadTitulacion actualizada = modalidadService.actualizar(id, request);
        return ResponseEntity.ok(actualizada);
    }

    // DELETE lógico /api/modalidades-titulacion/{id} → desactivar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Long id) {
        modalidadService.desactivar(id);
        return ResponseEntity.noContent().build();
    }
}
