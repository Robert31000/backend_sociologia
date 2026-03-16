package com.example.DTO;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank
        String registro,
        @NotBlank
        String password
        ) {

}
