package com.example.egresados_uagrm.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.DTO.DefensaProyectoRequest;
import com.example.egresados_uagrm.entity.DefensaProyecto;
import com.example.egresados_uagrm.entity.EstadoDefensaProyecto;
import com.example.egresados_uagrm.entity.ModalidadTitulacion;
import com.example.egresados_uagrm.repository.DefensaProyectoRepository;
import com.example.egresados_uagrm.repository.EstadoDefensaProyectoRepository;
import com.example.egresados_uagrm.repository.ModalidadTitulacionRepository;

@Service
public class DefensaProyectoService {

    private final DefensaProyectoRepository defensaRepo;
    private final EstadoDefensaProyectoRepository estadoRepo;
    private final ModalidadTitulacionRepository modalidadRepo;

    public DefensaProyectoService(
            DefensaProyectoRepository defensaRepo,
            EstadoDefensaProyectoRepository estadoRepo,
            ModalidadTitulacionRepository modalidadRepo) {
        this.defensaRepo = defensaRepo;
        this.estadoRepo = estadoRepo;
        this.modalidadRepo = modalidadRepo;
    }

    private EstadoDefensaProyecto getEstadoOrThrow(Long estadoId) {
        return estadoRepo.findById(estadoId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Estado de defensa no encontrado con id " + estadoId));
    }

    public DefensaProyecto crear(DefensaProyectoRequest request) {
        DefensaProyecto d = new DefensaProyecto();
        d.setNombrePostulante(request.nombrePostulante());
        d.setTema(request.tema());
        d.setTribunalExaminador(request.tribunalExaminador());
        d.setPresidente(request.presidente());
        d.setSecretario(request.secretario());
        d.setFechaDefensa(request.fechaDefensa());
        d.setNota(request.nota());
        d.setModalidad(getModalidadOrThrow(request.modalidadId()));
        d.setDocenteGuia(request.docenteGuia());
        d.setNumeroActa(request.numeroActa());
        d.setTelefono(request.telefono());

        // 🔹 FK
        d.setEstado(getEstadoOrThrow(request.estadoId()));

        return defensaRepo.save(d);
    }

    public List<DefensaProyecto> listarTodas() {
        return defensaRepo.findAll();
    }

    public DefensaProyecto obtenerPorId(Long id) {
        return defensaRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Defensa no encontrada con id " + id));
    }

    public DefensaProyecto actualizar(Long id, DefensaProyectoRequest request) {
        DefensaProyecto d = obtenerPorId(id);

        d.setNombrePostulante(request.nombrePostulante());
        d.setTema(request.tema());
        d.setTribunalExaminador(request.tribunalExaminador());
        d.setPresidente(request.presidente());
        d.setSecretario(request.secretario());
        d.setFechaDefensa(request.fechaDefensa());
        d.setNota(request.nota());
        d.setModalidad(getModalidadOrThrow(request.modalidadId()));
        d.setDocenteGuia(request.docenteGuia());
        d.setNumeroActa(request.numeroActa());
        d.setTelefono(request.telefono());
        d.setEstado(getEstadoOrThrow(request.estadoId()));

        return defensaRepo.save(d);
    }

    public void eliminar(Long id) {
        defensaRepo.deleteById(id);
    }

    private ModalidadTitulacion getModalidadOrThrow(Long modalidadId) {
        return modalidadRepo.findById(modalidadId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Modalidad no encontrada con id " + modalidadId));
    }

}
