package com.moviles.dental.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record OdontologoRequest(
        @Schema(example = "3", description = "Usuario existente con rol ODONTOLOGO") @NotNull Integer usuarioId,
        @Schema(example = "Endodoncia") @NotBlank @Size(max = 60) String especialidad,
        @Schema(example = "COP-67890") @NotBlank @Size(max = 20) String colegiatura) {
}
