package com.moviles.dental.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record PacienteRequest(
        @Schema(example = "72345678") @NotBlank @Pattern(regexp = "\\d{8}", message = "debe tener 8 digitos") String dni,
        @Schema(example = "Juan Carlos") @NotBlank @Size(max = 80) String nombres,
        @Schema(example = "Perez Quispe") @NotBlank @Size(max = 80) String apellidos,
        @Schema(example = "987654321") @Size(max = 15) String telefono,
        @Schema(example = "juan.perez@gmail.com") @Email @Size(max = 100) String correo,
        @Schema(example = "1995-04-20") @Past LocalDate fechaNacimiento) {
}
