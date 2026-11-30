package com.moviles.dental.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ServicioRequest(
        @Schema(example = "Blanqueamiento") @NotBlank @Size(max = 80) String nombre,
        @Schema(example = "350.00") @NotNull @DecimalMin("0.00") @Digits(integer = 6, fraction = 2) BigDecimal precio) {
}
