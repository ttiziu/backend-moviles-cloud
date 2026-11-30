package com.moviles.dental.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ConsultorioRequest(@Schema(example = "Consultorio 3") @NotBlank @Size(max = 40) String nombre) {
}
