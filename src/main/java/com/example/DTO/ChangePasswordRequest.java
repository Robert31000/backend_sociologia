package com.example.DTO;

import jakarta.validation.constraints.NotBlank;

import jakarta.validation.constraints.Size;

public record ChangePasswordRequest(
        @NotBlank
        String registro,
        @NotBlank
        String oldPassword,
        @NotBlank
        @Size(min = 6)
        String newPassword
        ) {

}
