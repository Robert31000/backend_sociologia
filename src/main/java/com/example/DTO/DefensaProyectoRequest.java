package com.example.DTO;

import java.time.LocalDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DefensaProyectoRequest(

        @NotBlank String nombrePostulante,

        @NotBlank String tema,

        @NotBlank String tribunalExaminador,

        @NotBlank String presidente,

        @NotBlank String secretario,

        @NotNull LocalDate fechaDefensa,

        @Min(0) @Max(100) Integer nota,

        Long modalidadId,

        @NotBlank String docenteGuia,

        String numeroActa,

        @NotBlank String telefono,
        @NotNull Long estadoId) {
}
