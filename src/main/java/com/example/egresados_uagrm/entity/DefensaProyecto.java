package com.example.egresados_uagrm.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "defensas_proyecto")
@Getter
@Setter
@NoArgsConstructor
public class DefensaProyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // NOMBRE DEL POSTULANTE
    @Column(name = "nombre_postulante", nullable = false, length = 200)
    private String nombrePostulante;

    // TEMA
    @Column(name = "tema", nullable = false, length = 500)
    private String tema;

    // TRIBUNAL EXAMINADOR (puedes separar luego en otra tabla)
    @Column(name = "tribunal_examinador", nullable = false, length = 500)
    private String tribunalExaminador;

    // PRESIDENTE
    @Column(name = "presidente", nullable = false, length = 150)
    private String presidente;

    // SECRETARIO
    @Column(name = "secretario", nullable = false, length = 150)
    private String secretario;

    // FECHA DE DEFENSA

    @Column(name = "fecha_defensa", nullable = false)
    private LocalDate fechaDefensa;

    // NOTA (0–100)
    @Column(name = "nota", nullable = false)
    private Integer nota;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "modalidad_id", nullable = false)
    private ModalidadTitulacion modalidad;

    // DOCENTE GUIA
    @Column(name = "docente_guia", nullable = false, length = 150)
    private String docenteGuia;

    // No. ACTA
    @Column(name = "numero_acta", nullable = false, length = 50)
    private String numeroActa;

    // No. Teléfono del postulante
    @Column(name = "telefono", nullable = false, length = 30)
    private String telefono;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estado_id", nullable = false)
    private EstadoDefensaProyecto estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "users_id") // si quieres que sea obligatorio: nullable = false
    private User creador;
}
