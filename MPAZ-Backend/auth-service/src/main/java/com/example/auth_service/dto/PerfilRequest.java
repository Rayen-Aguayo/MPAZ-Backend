package com.example.auth_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Modificación de perfil. Para cambiar la clave hay que enviar claveActual y claveNueva. */
public record PerfilRequest(
        @NotBlank @Size(min = 3, max = 100) String nombre,
        String claveActual,
        @Size(min = 6, max = 100) String claveNueva) {
}
