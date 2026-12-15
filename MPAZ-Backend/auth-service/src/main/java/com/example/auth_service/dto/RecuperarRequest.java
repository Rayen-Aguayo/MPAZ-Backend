package com.example.auth_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Recuperación de clave: se verifica usuario + nombre completo y se fija una clave nueva. */
public record RecuperarRequest(
        @NotBlank String username,
        @NotBlank String nombre,
        @NotBlank @Size(min = 6, max = 100) String nuevaClave) {
}
