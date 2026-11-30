package com.moviles.dental.dto;

import com.moviles.dental.entity.Rol;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

/** password es obligatorio al crear; al actualizar, si viene vacio se mantiene el actual. */
public record UsuarioRequest(
        @Schema(example = "Luis Ramos") @NotBlank @Size(max = 100) String nombre,
        @Schema(example = "luis.ramos@dental.com") @NotBlank @Email @Size(max = 100) String correo,
        @Schema(example = "Luis12345", description = "Min 8 caracteres. Al actualizar, vacio = no cambia")
        @Size(min = 8, max = 72) String password,
        @Schema(example = "ODONTOLOGO") @NotNull Rol rol) {
}
