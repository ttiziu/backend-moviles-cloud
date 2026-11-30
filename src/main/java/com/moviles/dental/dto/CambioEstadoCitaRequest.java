package com.moviles.dental.dto;

import com.moviles.dental.entity.EstadoCita;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CambioEstadoCitaRequest(
        @Schema(example = "CANCELADA") @NotNull EstadoCita estado,
        @Schema(example = "El paciente reprogramara por viaje", description = "Obligatorio si estado = CANCELADA")
        @Size(max = 200) String motivoCancelacion) {
}
