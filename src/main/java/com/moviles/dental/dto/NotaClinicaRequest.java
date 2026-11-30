package com.moviles.dental.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record NotaClinicaRequest(
        @Schema(example = "1", description = "El paciente y el odontologo se toman de la cita") @NotNull Integer citaId,
        @Schema(example = "Caries en pieza 36") @NotBlank @Size(max = 300) String diagnostico,
        @Schema(example = "Curacion con resina") @Size(max = 300) String procedimiento,
        @Schema(example = "Control en 6 meses. Evitar bebidas frias por 24 h.") String observaciones) {
}
