package com.example.DTO;

import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record EgresadoRegisterRequest(

        @NotBlank
        String nombre,

        @NotBlank
        String apellido,

        @NotBlank
        String sexo,

        @Min(18)
        @Max(100)
        Integer edad,

        @NotBlank
        String registro,

        @Email
        @NotBlank
        String email,

        @NotBlank
        String ci,

        // Facultades: por ahora nombre de la facultad en texto.
        // Más adelante lo puedes cambiar a Long facultadId.
        @NotBlank
        String facultad,

        // El egresado puede tener varias carreras.
        // Puedes enviar desde el frontend un array de strings.
        @NotEmpty
        List<@NotBlank String> carreras,

        @NotBlank
        @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
        String password

) { }
