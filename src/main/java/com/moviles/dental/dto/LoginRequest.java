package com.moviles.dental.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @Schema(example = "admin@dental.com") @NotBlank @Email String correo,
        @Schema(example = "la-clave-de-ADMIN_PASSWORD") @NotBlank String password) {
}
