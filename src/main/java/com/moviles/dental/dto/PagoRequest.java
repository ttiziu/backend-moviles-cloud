package com.moviles.dental.dto;

import com.moviles.dental.entity.MetodoPago;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record PagoRequest(
        @Schema(example = "1") @NotNull Integer citaId,
        @Schema(example = "1") @NotNull Integer servicioId,
        @Schema(example = "80.00", description = "Opcional: si no viene se usa el precio del servicio")
        @DecimalMin("0.00") @Digits(integer = 6, fraction = 2) BigDecimal monto,
        @Schema(example = "YAPE") @NotNull MetodoPago metodo) {
}
