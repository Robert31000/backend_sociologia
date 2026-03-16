package com.example.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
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
        @NotBlank
        @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
        String password
        ) {

}
