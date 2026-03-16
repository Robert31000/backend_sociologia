package com.example.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EmpleadorRegisterRequest(

        @NotBlank
        String nombreContacto,

        @NotBlank
        String apellidoContacto,

        @NotBlank
        String empresa,

        @NotBlank
        String cargo,

        @Email
        @NotBlank
        String email,

        @NotBlank
        String telefono,

        @NotBlank
        @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
        String password

) { }
