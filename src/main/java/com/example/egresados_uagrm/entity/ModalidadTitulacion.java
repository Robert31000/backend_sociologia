package com.example.egresados_uagrm.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "modalidades_titulacion")
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
public class ModalidadTitulacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Ej: "TESIS_GRADO", "TRABAJO_DIRIGIDO", "EXCELENCIA"
    @Column(nullable = false, unique = true, length = 50)
    private String codigo;

    // Ej: "Tesis de Grado"
    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(length = 255)
    private String descripcion;

    private boolean activo = true;

    // getters y setters
}
