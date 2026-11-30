package com.moviles.dental.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record PacienteRequest(
        @Schema(example = "40123456") @NotBlank @Pattern(regexp = "\\d{8}", message = "debe tener 8 digitos") String dni,
        @Schema(example = "Rosa Isabel") @NotBlank @Size(max = 80) String nombres,
        @Schema(example = "Huaman Flores") @NotBlank @Size(max = 80) String apellidos,
        @Schema(example = "956789123") @Size(max = 15) String telefono,
        @Schema(example = "rosa.huaman@gmail.com") @Email @Size(max = 100) String correo,
        @Schema(example = "2001-07-12") @Past LocalDate fechaNacimiento) {
}
