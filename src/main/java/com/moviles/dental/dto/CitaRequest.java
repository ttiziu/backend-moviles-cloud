package com.moviles.dental.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public record CitaRequest(
        @Schema(example = "1") @NotNull Integer pacienteId,
        @Schema(example = "1") @NotNull Integer odontologoId,
        @Schema(example = "1") @NotNull Integer consultorioId,
        @Schema(example = "2026-12-15") @NotNull LocalDate fecha,
        @Schema(type = "string", example = "11:00") @NotNull LocalTime horaInicio,
        @Schema(type = "string", example = "11:30") @NotNull LocalTime horaFin) {
}
